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
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import com.sun.star.frame.XStorable;
import com.sun.star.lang.XComponent;
import com.sun.star.lib.uno.adapter.OutputStreamToXOutputStreamAdapter;
import com.sun.star.task.ErrorCodeIOException;
import com.sun.star.uno.XComponentContext;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.document.DocumentFormat;
import org.jodconverter.core.job.DocumentSpecs;
import org.jodconverter.core.job.SourceDocumentSpecs;
import org.jodconverter.core.job.TargetDocumentSpecs;
import org.jodconverter.core.office.OfficeContext;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.util.AssertUtils;
import org.jodconverter.local.filter.FilterChain;
import org.jodconverter.local.filter.RefreshFilter;
import org.jodconverter.local.office.LocalOfficeContext;
import org.jodconverter.local.office.LocalOfficeUtils;
import org.jodconverter.local.office.utils.Info;
import org.jodconverter.local.office.utils.Lo;

/**
 * Represents the default behavior for a local conversion task.
 */
public class LocalConversionTask extends AbstractLocalOfficeTask {

    private static final String ERROR_MESSAGE_STORE = "Could not store document: ";

    private static final Logger LOGGER = LoggerFactory.getLogger(LocalConversionTask.class);

    private final TargetDocumentSpecs target;

    private final FilterChain filterChain;

    private final Map<String, Object> storeProperties;

    /**
     * Creates a new conversion task from a specified source to a specified target.
     *
     * @param source The source specifications for the conversion.
     * @param target The target specifications for the conversion.
     * @param useStreamAdapters Indicates whether document are loaded/stored using stream adapters.
     * @param loadProperties The load properties to be applied when loading the document. These
     *     properties are added after the load properties of the document format specified in the
     *     {@code source} arguments.
     * @param storeProperties The store properties to be applied when storing the document. These
     *     properties are added after the store properties of the document format specified in the
     *     {@code target} arguments.
     * @param filterChain The filter chain to use with this task.
     */
    public LocalConversionTask(@NonNull final SourceDocumentSpecs source, @NonNull final TargetDocumentSpecs target, final boolean useStreamAdapters, @Nullable final Map<@NonNull String, @NonNull Object> loadProperties, @Nullable final Map<@NonNull String, @NonNull Object> storeProperties, @Nullable final FilterChain filterChain) {
        super(source, useStreamAdapters, loadProperties);
        this.target = target;
        this.filterChain = Optional.ofNullable(filterChain).orElse(RefreshFilter.CHAIN).copy();
        this.storeProperties = storeProperties;
    }

    @Override
    public void execute(@NonNull final OfficeContext context) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Gets the office properties to apply when the converted
    // document will be saved as the output file.
    private Map<String, Object> getStoreProperties(final XComponent document) throws OfficeException {
        AssertUtils.notNull(target.getFormat(), "Target format must not be null");
        final Map<String, Object> storeProps = new HashMap<>();
        appendProperties(storeProps, target.getFormat().getStoreProperties(LocalOfficeUtils.getDocumentFamily(document)));
        appendProperties(storeProps, storeProperties);
        return storeProps;
    }

    // Modifies the document after it has been loaded and before
    // it gets saved in the new format.
    protected void modifyDocument(@NonNull final OfficeContext context, @NonNull final XComponent document) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Stores the converted document as the output file.
    protected void storeDocument(@NonNull final XComponent document, @NonNull final File targetFile) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void storeDocumentToURL(final XStorable storable, final File targetFile, final Map<String, Object> storeProps) throws com.sun.star.uno.Exception, OfficeException {
        if (useStreamAdapters) {
            try (FileOutputStream outputStream = new FileOutputStream(targetFile)) {
                storeProps.put("OutputStream", new OutputStreamToXOutputStreamAdapter(outputStream));
                storable.storeToURL("private:stream", toUnoProperties(storeProps));
            } catch (IOException exception) {
                throw new OfficeException(ERROR_MESSAGE_STORE + targetFile.getName(), exception);
            }
        } else {
            storable.storeToURL(toUrl(targetFile), toUnoProperties(storeProps));
        }
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
