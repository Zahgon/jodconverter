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
package org.jodconverter.remote.task;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import org.apache.http.HttpEntity;
import org.apache.http.client.fluent.Executor;
import org.apache.http.client.fluent.Request;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jodconverter.core.document.DocumentFormat;
import org.jodconverter.core.job.SourceDocumentSpecs;
import org.jodconverter.core.job.TargetDocumentSpecs;
import org.jodconverter.core.office.OfficeContext;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.util.StringUtils;
import org.jodconverter.remote.office.RemoteOfficeContext;
import org.jodconverter.remote.office.RequestConfig;

/**
 * Represents the default behavior for a remote conversion task.
 */
public class RemoteConversionTask extends AbstractRemoteOfficeTask {

    private static final Logger LOGGER = LoggerFactory.getLogger(RemoteConversionTask.class);

    private static final String FILTER_DATA = "FilterData";

    private static final String FILTER_DATA_PREFIX_PARAM = "fd";

    private static final String LOAD_PROPERTIES_PREFIX_PARAM = "l";

    private static final String STORE_PROPERTIES_PREFIX_PARAM = "s";

    private final TargetDocumentSpecs target;

    /**
     * Creates a new conversion task from a specified source to a specified target.
     *
     * @param source The source specifications for the conversion.
     * @param target The target specifications for the conversion.
     */
    public RemoteConversionTask(@NonNull final SourceDocumentSpecs source, @NonNull final TargetDocumentSpecs target) {
        super(source);
        this.target = target;
    }

    @SuppressWarnings("unchecked")
    private void addPropertiesToBuilder(final URIBuilder uriBuilder, final String parameterPrefix, final Map<String, Object> properties) {
        if (properties != null) {
            for (final Map.Entry<String, Object> entry : properties.entrySet()) {
                final String key = entry.getKey();
                final Object value = entry.getValue();
                // First, check if we are dealing with the FilterData property
                if (FILTER_DATA.equalsIgnoreCase(key) && value instanceof Map) {
                    // Add all the FilterData properties
                    for (final Map.Entry<String, Object> fdentry : ((Map<String, Object>) value).entrySet()) {
                        uriBuilder.addParameter(parameterPrefix + FILTER_DATA_PREFIX_PARAM + fdentry.getKey(), fdentry.getValue().toString());
                    }
                } else {
                    uriBuilder.addParameter(parameterPrefix + key, value.toString());
                }
            }
        }
    }

    @Override
    public void execute(@NonNull final OfficeContext context) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String buildUrl(final String connectionUrl) {
        // an example URL is like:
        // http://localhost:9980/lool/convert-to/docx
        return StringUtils.appendIfMissing(connectionUrl, "/") + Objects.requireNonNull(target.getFormat()).getExtension();
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
