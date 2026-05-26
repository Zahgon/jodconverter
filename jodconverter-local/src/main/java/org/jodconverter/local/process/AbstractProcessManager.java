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
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.util.StringUtils;

/**
 * Base class for all process manager implementations included in the standard JODConverter
 * distribution.
 */
public abstract class AbstractProcessManager implements ProcessManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractProcessManager.class);

    /**
     * Initializes a new instance of the class.
     */
    protected AbstractProcessManager() {
        super();
    }

    private String buildOutput(final List<String> lines) {
        Objects.requireNonNull(lines, "lines must not be null");
        // Ignore empty lines
        return lines.stream().filter(StringUtils::isNotBlank).collect(Collectors.joining("\n"));
    }

    /**
     * Executes the specified command and return the output.
     *
     * @param cmdarray An array containing the command to call and its arguments.
     * @return The command execution output.
     * @throws IOException If an I/O error occurs.
     */
    @NonNull
    protected List<@NonNull String> execute(@NonNull final String... cmdarray) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long findPid(@NonNull final ProcessQuery query) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the command to be executed to get a snapshot of all the running processes identified by
     * the specified argument (process).
     *
     * @param process The name of the process to query for.
     * @return An array containing the command to call and its arguments.
     */
    @NonNull
    protected abstract String[] getRunningProcessesCommand(String process);

    /**
     * Gets the pattern to be used to match an output line containing the information about a running
     * process. The output lines being tested against this pattern are the result of the execution of
     * the command returned by the getRunningProcessesCommand function.
     *
     * @return The pattern.
     * @see #getRunningProcessesCommand(String)
     */
    @NonNull
    protected abstract Pattern getRunningProcessLinePattern();
}
