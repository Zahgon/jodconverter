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
package org.jodconverter.local.task;

import static org.jodconverter.local.office.LocalOfficeUtils.toUnoProperties;
import static org.jodconverter.local.office.LocalOfficeUtils.toUrl;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import com.sun.star.frame.XComponentLoader;
import com.sun.star.lang.XComponent;
import com.sun.star.lib.uno.adapter.ByteArrayToXInputStreamAdapter;
import com.sun.star.task.*;
import com.sun.star.util.CloseVetoException;
import com.sun.star.util.XCloseable;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.job.SourceDocumentSpecs;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.task.AbstractOfficeTask;
import org.jodconverter.core.util.AssertUtils;
import org.jodconverter.local.LocalConverter;
import org.jodconverter.local.office.LocalOfficeContext;
import org.jodconverter.local.office.PasswordProtectedException;
import org.jodconverter.local.office.utils.Lo;

/**
 * Base class for all local office tasks implementation.
 *
 * @see org.jodconverter.core.task.OfficeTask
 */
public abstract class AbstractLocalOfficeTask extends AbstractOfficeTask implements PasswordProtectedExceptionSupportTask {

    private static final Logger LOGGER = LoggerFactory.getLogger(AbstractLocalOfficeTask.class);

    private static final String ERROR_MESSAGE_LOAD = "Could not open document: ";

    protected final Map<String, Object> loadProperties;

    protected final boolean useStreamAdapters;

    private PasswordInteractionHandler passwordPasswordInteractionHandler;

    /**
     * Handler used to detect password-protected file.
     */
    private static class PasswordInteractionHandler implements XInteractionHandler {

        private PasswordRequest passwordRequest;

        private String documentName;

        /**
         * Gets the password interaction request that has been made, if any.
         *
         * @return The password interaction request that has been made, ot null if no password
         *     interaction request was made.
         */
        public PasswordRequest getPasswordRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets whether a password interaction request has been made.
         *
         * @return {@code true} if a password interaction request was made, {@code false} otherwise.
         */
        public boolean hasPasswordInteractionRequest() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the name of the document (more properly, the URL of the document), for which the request
         * was made.
         *
         * @return The name of the document for which the request was made, null if no password
         *     interaction request was made, or "NA" if an interaction was made, but the document name
         *     is unknown.
         */
        public String getDocumentName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void handle(final XInteractionRequest interactionRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static void appendProperties(@NonNull final Map<@NonNull String, @NonNull Object> properties, @Nullable final Map<@NonNull String, @NonNull Object> toAddProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new task with the specified source document.
     *
     * @param source The source specifications of the document.
     */
    public AbstractLocalOfficeTask(@NonNull final SourceDocumentSpecs source) {
        this(source, false);
    }

    /**
     * Creates a new task with the specified source document.
     *
     * @param source The source specifications of the document.
     * @param useStreamAdapters Indicates whether document are loaded/stored using stream adapters.
     */
    public AbstractLocalOfficeTask(@NonNull final SourceDocumentSpecs source, final boolean useStreamAdapters) {
        this(source, useStreamAdapters, null);
    }

    /**
     * Creates a new task with the specified source document.
     *
     * @param source The source specifications of the document.
     * @param useStreamAdapters Indicates whether document are loaded/stored using stream adapters.
     * @param loadProperties The load properties to be applied when loading the document. These
     *     properties are added before the load properties of the document format specified in the
     *     {@code source} arguments.
     */
    public AbstractLocalOfficeTask(@NonNull final SourceDocumentSpecs source, final boolean useStreamAdapters, @Nullable final Map<@NonNull String, @NonNull Object> loadProperties) {
        super(source);
        this.useStreamAdapters = useStreamAdapters;
        this.loadProperties = loadProperties;
    }

    // Gets the office properties to apply when the input file will be loaded.
    @NonNull
    protected Map<@NonNull String, @NonNull Object> getLoadProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Loads the document from the specified source file.
    @NonNull
    protected XComponent loadDocument(@NonNull final LocalOfficeContext context, @NonNull final File sourceFile) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private XComponent loadDocumentFromURL(final XComponentLoader loader, final File sourceFile, final Map<String, Object> loadProps) throws com.sun.star.uno.Exception, OfficeException {
        XComponent document = null;
        try {
            if (useStreamAdapters) {
                try {
                    final byte[] bytes = Files.readAllBytes(sourceFile.toPath());
                    loadProps.put("InputStream", new ByteArrayToXInputStreamAdapter(bytes));
                    document = loader.loadComponentFromURL("private:stream", "_blank", 0, toUnoProperties(loadProps));
                } catch (IOException exception) {
                    throw new OfficeException(ERROR_MESSAGE_LOAD + sourceFile.getName(), exception);
                }
            } else {
                document = loader.loadComponentFromURL(toUrl(sourceFile), "_blank", 0, toUnoProperties(loadProps));
            }
        } catch (com.sun.star.lang.DisposedException exception) {
            // LibreOffice 24+ will throw this exception for password protection.
            handlePasswordProtection(document, loadProps);
            throw exception;
        }
        // Handle password protection request to throw a meaningful exception, if required.
        handlePasswordProtection(document, loadProps);
        return document;
    }

    // Closes the specified document.
    protected void closeDocument(@Nullable final XComponent document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handlePasswordProtection(final XComponent document, final Map<String, Object> loadProps) throws OfficeException {
        if (document == null && passwordPasswordInteractionHandler != null && passwordPasswordInteractionHandler.hasPasswordInteractionRequest()) {
            throw new PasswordProtectedException("Document password requested for " + passwordPasswordInteractionHandler.getDocumentName(), passwordPasswordInteractionHandler.getPasswordRequest());
        }
    }

    @Override
    public boolean hasPasswordInteractionRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
