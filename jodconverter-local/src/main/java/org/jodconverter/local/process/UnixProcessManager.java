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
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * {@link org.jodconverter.local.process.ProcessManager} implementation for *nix systems. Uses the
 * {@code ps} and {@code kill} commands.
 *
 * <p>Works for Linux. Works for Solaris too, except that the command line string returned by {@code
 * ps} there is limited to 80 characters and this affects {@link #findPid(ProcessQuery)}.
 */
public class UnixProcessManager extends AbstractProcessManager {

    private static final Pattern PS_OUTPUT_LINE = Pattern.compile("^\\s*(?<Pid>\\d+)\\s+(?<CommandLine>.*)$");

    private String[] runAsArgs;

    /**
     * This class is required in order to create the default UnixProcessManager only on demand, as
     * explained by the Initialization-on-demand holder idiom:
     * https://www.wikiwand.com/en/Initialization-on-demand_holder_idiom
     */
    private static class // NOPMD - Disable utility class name rule violation
    DefaultHolder {

        /* default */
        static final UnixProcessManager INSTANCE = new UnixProcessManager();
    }

    /**
     * Gets the default instance of {@code UnixProcessManager}.
     *
     * @return The default {@code UnixProcessManager} instance.
     */
    @NonNull
    public static UnixProcessManager getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    protected List<@NonNull String> execute(@NonNull final String... cmdarray) throws IOException {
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

    @Override
    public void kill(@Nullable final Process process, final long pid) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets The sudo command arguments.
     *
     * @param runAsArgs The sudo command arguments.
     */
    public void setRunAsArgs(@NonNull final String... runAsArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
