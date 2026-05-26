/*
 * Copyright (c) 2004 - 2012; Mirko Nasato and contributors
 *               2016 - 2022; Simon Braconnier and contributors
 *               2022 - present; JODConverter
 *
 * This file is part of JODConverter - Java OpenDocument Converter.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jodconverter.local.office;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import com.sun.star.beans.PropertyValue;
import com.sun.star.lang.XComponent;
import com.sun.star.lang.XServiceInfo;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.document.DocumentFamily;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.util.AssertUtils;
import org.jodconverter.core.util.OSUtils;
import org.jodconverter.core.util.StringUtils;
import org.jodconverter.local.office.utils.Lo;
import org.jodconverter.local.office.utils.Props;
import org.jodconverter.local.process.FreeBSDProcessManager;
import org.jodconverter.local.process.MacProcessManager;
import org.jodconverter.local.process.ProcessManager;
import org.jodconverter.local.process.PureJavaProcessManager;
import org.jodconverter.local.process.UnixProcessManager;
import org.jodconverter.local.process.WindowsProcessManager;

/**
 * Provides helper functions for local office.
 */
public final class LocalOfficeUtils {

    public static final int DEFAULT_PORT = 2002;

    private static final String EXECUTABLE_DEFAULT = "program/soffice.bin";

    private static final String EXECUTABLE_MAC = "program/soffice";

    private static final String EXECUTABLE_MAC_41 = "MacOS/soffice";

    private static final String EXECUTABLE_WINDOWS = "program/soffice.exe";

    private static final Logger LOGGER = LoggerFactory.getLogger(LocalOfficeUtils.class);

    /**
     * This class is required in order to create a default office home only on demand, as explained by
     * the Initialization-on-demand holder idiom: <a
     * href="https://www.wikiwand.com/en/Initialization-on-demand_holder_idiom">Initialization-on-demand
     * holder idiom</a>
     */
    private static class DefaultOfficeHomeHolder {

        /* default */
        static final File INSTANCE;

        static {
            if (StringUtils.isNotBlank(System.getProperty("office.home"))) {
                INSTANCE = new File(System.getProperty("office.home"));
            } else if (OSUtils.IS_OS_WINDOWS) {
                // Try to find the most recent version of LibreOffice or OpenOffice,
                // starting with the 64-bit version. %ProgramFiles(x86)% on 64-bit
                // machines; %ProgramFiles% on 32-bit ones
                final String programFiles64 = System.getenv("ProgramFiles");
                final String programFiles32 = System.getenv("ProgramFiles(x86)");
                INSTANCE = findOfficeHome(EXECUTABLE_WINDOWS, programFiles64 + File.separator + "LibreOffice", programFiles32 + File.separator + "LibreOffice", programFiles64 + File.separator + "LibreOffice 5", programFiles32 + File.separator + "LibreOffice 5", programFiles64 + File.separator + "LibreOffice 4", programFiles32 + File.separator + "LibreOffice 4", programFiles32 + File.separator + "OpenOffice 4", programFiles64 + File.separator + "LibreOffice 3", programFiles32 + File.separator + "LibreOffice 3", programFiles32 + File.separator + "OpenOffice.org 3");
            } else if (OSUtils.IS_OS_MAC) {
                File homeDir = findOfficeHome(EXECUTABLE_MAC_41, "/Applications/LibreOffice.app/Contents", "/Applications/OpenOffice.app/Contents", "/Applications/OpenOffice.org.app/Contents");
                if (homeDir == null) {
                    homeDir = findOfficeHome(EXECUTABLE_MAC, "/Applications/LibreOffice.app/Contents", "/Applications/OpenOffice.app/Contents", "/Applications/OpenOffice.org.app/Contents");
                }
                INSTANCE = homeDir;
            } else {
                // UNIX
                // Linux or other *nix variants
                INSTANCE = findOfficeHome(EXECUTABLE_DEFAULT, // LibreOffice
                "/usr/lib64/libreoffice", "/usr/lib/libreoffice", "/usr/local/lib64/libreoffice", "/usr/local/lib/libreoffice", "/opt/libreoffice", // https://github.com/jodconverter/jodconverter/issues/386
                "/opt/libreoffice24.2", "/usr/lib64/libreoffice24.2", "/usr/lib/libreoffice24.2", "/usr/local/lib64/libreoffice24.2", "/usr/local/lib/libreoffice24.2", // OpenOffice
                "/usr/lib64/openoffice", "/usr/lib64/openoffice.org3", "/usr/lib64/openoffice.org", "/usr/lib/openoffice", "/usr/lib/openoffice.org3", "/usr/lib/openoffice.org", "/opt/openoffice4", "/opt/openoffice.org3");
            }
            LOGGER.debug("Default office home set to {}", INSTANCE);
        }

        private static File findOfficeHome(final String executablePath, final String... homePaths) {
            return Stream.of(homePaths).filter(homePath -> Files.isRegularFile(Paths.get(homePath, executablePath))).findFirst().map(File::new).orElse(null);
        }
    }

    /**
     * Find the best process manager that will be used to retrieve a process PID and to kill a process
     * by PID.
     *
     * @return The best process manager according to the current OS.
     */
    @NonNull
    public static ProcessManager findBestProcessManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds an array of {@link OfficeUrl} from an array of port numbers and an array of pipe names.
     *
     * @param portNumbers The port numbers from which office URLs will be created, may be null.
     * @param pipeNames The pipe names from which office URLs will be created, may be null.
     * @return an list of office URL. If both arguments are null, then an array is returned with a
     *     single office URL, using the default port number 2002.
     */
    @NonNull
    static List<@NonNull OfficeUrl> buildOfficeUrls(@Nullable final List<@NonNull Integer> portNumbers, @Nullable final List<@NonNull String> pipeNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds an array of {@link OfficeUrl} from an array of port numbers and an array of pipe names.
     *
     * @param host The host to which open ports belong, may be null.
     * @param portNumbers The port numbers from which office URLs will be created, may be null.
     * @param pipeNames The pipe names from which office URLs will be created, may be null.
     * @param websocketUrls The websocket urls from which office URLs will be created, may be null.
     * @return a list of office URL. If both arguments are null, then an array is returned with a
     *     single office URL, using the default port number 2002.
     */
    /* default */
    @NonNull
    static List<@NonNull OfficeUrl> buildOfficeUrls(@Nullable final String host, @Nullable final List<@NonNull Integer> portNumbers, @Nullable final List<@NonNull String> pipeNames, @Nullable final List<@NonNull String> websocketUrls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the default office home directory, which is auto-detected.
     *
     * @return A {@code File} instance that is the directory where lives the first detected office
     *     installation.
     */
    @NonNull
    public static File getDefaultOfficeHome() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the {@link DocumentFamily} of the specified document, without throwing an exception if not
     * found.
     *
     * @param document The document whose family will be returned. Must not be null.
     * @return The {@link DocumentFamily} for the specified document, or {@code null} if the document
     *     does not represent any supported document family.
     */
    @Nullable
    public static DocumentFamily getDocumentFamilySilently(@NonNull final XComponent document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the {@link DocumentFamily} of the specified document.
     *
     * @param document The document whose family will be returned. Must not be null.
     * @return The {@link DocumentFamily} for the specified document.
     * @throws OfficeException If the document family cannot be retrieved.
     */
    @NonNull
    public static DocumentFamily getDocumentFamily(@NonNull final XComponent document) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the office executable within an office installation.
     *
     * @param officeHome The root (home) directory of the office installation.
     * @return Aninstance of the executable file.
     */
    @NonNull
    public static File getOfficeExecutable(@NonNull final File officeHome) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a regular java map to an array of {@code PropertyValue}, usable as arguments with UNO
     * interface types.
     *
     * @param properties The map to convert.
     * @return An array of {@code PropertyValue}.
     */
    @NonNull
    public static PropertyValue[] toUnoProperties(@NonNull final Map<@NonNull String, @NonNull Object> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a URL from the specified file as expected by office.
     *
     * @param file The file for which a URL will be constructed.
     * @return A valid office URL.
     */
    @NonNull
    public static String toUrl(@NonNull final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates that the specified File instance is a valid office home directory.
     *
     * @param officeHome The home to validate.
     * @exception IllegalStateException If the specified directory if not a valid office home
     *     directory.
     */
    public static void validateOfficeHome(@NonNull final File officeHome) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates that the specified File instance is a valid office template profile directory.
     *
     * @param templateProfileDir The directory to validate.
     * @exception IllegalStateException If the specified directory is not a valid office template
     *     profile directory.
     */
    public static void validateOfficeTemplateProfileDirectory(@Nullable final File templateProfileDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Suppresses default constructor, ensuring non-instantiability.
    private LocalOfficeUtils() {
        throw new AssertionError("Utility class must not be instantiated");
    }
}
