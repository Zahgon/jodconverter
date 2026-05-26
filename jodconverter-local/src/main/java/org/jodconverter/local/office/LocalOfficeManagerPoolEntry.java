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

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.office.AbstractOfficeManagerPoolEntry;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.task.OfficeTask;
import org.jodconverter.local.task.PasswordProtectedExceptionSupportTask;

/**
 * An {@link LocalOfficeManagerPoolEntry} is responsible to execute tasks submitted through a {@link
 * org.jodconverter.local.office.LocalOfficeManager}. It will submit tasks to its inner {@link
 * LocalOfficeProcessManager} and wait until the task is done or a configured task execution timeout
 * is reached.
 *
 * <p>An {@link LocalOfficeManagerPoolEntry} is also responsible to restart an office process when
 * the maximum number of tasks per process is reached.
 *
 * @see org.jodconverter.local.office.LocalOfficeManager
 * @see LocalOfficeProcessManager
 */
class LocalOfficeManagerPoolEntry extends AbstractOfficeManagerPoolEntry {

    private static final Logger LOGGER = LoggerFactory.getLogger(LocalOfficeManagerPoolEntry.class);

    private final int maxTasksPerProcess;

    private final LocalOfficeProcessManager officeProcessManager;

    private final AtomicInteger taskCount = new AtomicInteger(0);

    private final AtomicBoolean disconnectExpected = new AtomicBoolean(false);

    private final AtomicReference<PasswordProtectedExceptionSupportTask> passwordProtectedExceptionSupportTask = new AtomicReference<>();

    /**
     * Creates a new pool entry for the specified office URL with the specified configuration.
     *
     * @param maxTasksPerProcess The maximum number of tasks an office process can execute before
     *     restarting.
     * @param taskExecutionTimeout The maximum time allowed to process a task. If the processing time
     *     of a task is longer than this timeout, this task will be aborted and the next task is
     *     processed.
     * @param officeProcessManager The office process manager.
     */
    /* default */
    LocalOfficeManagerPoolEntry(final int maxTasksPerProcess, final long taskExecutionTimeout, final LocalOfficeProcessManager officeProcessManager) {
        super(taskExecutionTimeout);
        this.officeProcessManager = officeProcessManager;
        this.maxTasksPerProcess = maxTasksPerProcess;
        // This connection event listener will be notified when a connection is established or
        // closed/lost to/from an office instance.
        final OfficeConnectionEventListener connectionEventListener = new OfficeConnectionEventListener() {

            // A connection is established.
            @Override
            public void connected(final OfficeConnectionEvent event) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            // A connection is closed/lost.
            @Override
            public void disconnected(final OfficeConnectionEvent event) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        // Listen to any connection events to the office instance.
        officeProcessManager.getConnection().addConnectionEventListener(connectionEventListener);
    }

    @Override
    public void doExecute(@NonNull final OfficeTask task) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void handleExecuteTimeoutException(@NonNull final TimeoutException timeoutEx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doStart() throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doStop() throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void restart() {
        // The manager is no longer available
        setAvailable(false);
        // Indicates that the disconnection to follow is expected
        disconnectExpected.set(true);
        // Restart the office instance
        officeProcessManager.restart();
    }
}
