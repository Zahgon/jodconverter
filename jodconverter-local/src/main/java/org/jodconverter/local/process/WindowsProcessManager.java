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
package org.jodconverter.local.process;

import java.io.IOException;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * {@link org.jodconverter.local.process.ProcessManager} implementation for Windows.
 *
 * <p>Requires wmic.exe and taskkill.exe, that should be available at least on Windows XP, Windows
 * Vista, and Windows 7 (except Home versions).
 */
public class WindowsProcessManager extends AbstractProcessManager {

    private static final Pattern PROCESS_GET_LINE = Pattern.compile("^\\s*(?<CommandLine>.*?)\\s+(?<Pid>\\d+)\\s*$");

    /**
     * This class is required in order to create the default WindowsProcessManager only on demand, as
     * explained by the Initialization-on-demand holder idiom:
     * https://www.wikiwand.com/en/Initialization-on-demand_holder_idiom
     */
    private static class // NOPMD - Disable utility class name rule violation
    DefaultHolder {

        /* default */
        static final WindowsProcessManager INSTANCE = new WindowsProcessManager();
    }

    /**
     * Gets the default instance of {@code WindowsProcessManager}.
     *
     * @return The default {@code WindowsProcessManager} instance.
     */
    @NonNull
    public static WindowsProcessManager getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    protected String[] getRunningProcessesCommand(@NonNull final String process) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    protected Pattern getRunningProcessLinePattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether the commands we need are available for a Windows OS.
     *
     * @return {@code true} If the required commands are available, {@code false} otherwise.
     */
    public boolean isUsable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void kill(@Nullable final Process process, final long pid) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
