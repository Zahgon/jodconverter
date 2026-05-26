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
package org.jodconverter.core.document;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.jodconverter.core.util.AssertUtils;

/**
 * A SimpleDocumentFormatRegistry contains a collection of document formats supported by office.
 */
public class SimpleDocumentFormatRegistry implements DocumentFormatRegistry {

    private final Map<String, DocumentFormat> fmtsByExtension = new HashMap<>();

    private final Map<String, DocumentFormat> fmtsByMediaType = new HashMap<>();

    /**
     * Add a new format to the registry.
     *
     * @param documentFormat The format to add.
     */
    public void addFormat(@NonNull final DocumentFormat documentFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add all the formats from a registry to this registry, overwriting the existing entry.
     *
     * @param registry The registry to add to this registry.
     */
    public void addRegistry(@Nullable final SimpleDocumentFormatRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public DocumentFormat getFormatByExtension(@NonNull final String extension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public DocumentFormat getFormatByMediaType(@NonNull final String mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public Set<@NonNull DocumentFormat> getOutputFormats(@NonNull final DocumentFamily documentFamily) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
