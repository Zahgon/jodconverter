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
package org.jodconverter.core.job;

import java.io.File;
import java.io.OutputStream;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.jodconverter.core.document.DocumentFormat;
import org.jodconverter.core.document.DocumentFormatRegistry;
import org.jodconverter.core.office.OfficeManager;
import org.jodconverter.core.office.TemporaryFileMaker;
import org.jodconverter.core.util.AssertUtils;
import org.jodconverter.core.util.FileUtils;

/**
 * Base class for all conversion job implementations with source format that is not yet applied to
 * the converter.
 *
 * @see ConversionJobWithOptionalSourceFormatUnspecified
 */
public abstract class AbstractConversionJobWithSourceFormatUnspecified implements ConversionJobWithOptionalSourceFormatUnspecified {

    private static final boolean DEFAULT_CLOSE_STREAM = true;

    protected final AbstractSourceDocumentSpecs source;

    protected final OfficeManager officeManager;

    protected final DocumentFormatRegistry formatRegistry;

    protected AbstractConversionJobWithSourceFormatUnspecified(@NonNull final AbstractSourceDocumentSpecs source, @NonNull final OfficeManager officeManager, @NonNull final DocumentFormatRegistry formatRegistry) {
        super();
        // All arguments are required.
        AssertUtils.notNull(source, "source must not be null");
        AssertUtils.notNull(officeManager, "officeManager must not be null");
        AssertUtils.notNull(formatRegistry, "formatRegistry must not be null");
        this.source = source;
        this.officeManager = officeManager;
        this.formatRegistry = formatRegistry;
    }

    @Override
    @NonNull
    public AbstractConversionJobWithSourceFormatUnspecified as(@NonNull final DocumentFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractConversionJob to(@NonNull final File target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractConversionJob to(@NonNull final OutputStream target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public AbstractConversionJob to(@NonNull final OutputStream target, final boolean closeStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configures the current conversion to write the result using the specified specifications.
     *
     * @param target The target specifications to use for the conversion.
     * @return The current conversion specification.
     */
    @NonNull
    protected abstract AbstractConversionJob to(@NonNull AbstractTargetDocumentSpecs target);

    private AbstractConversionJob toInternal(final AbstractTargetDocumentSpecs target) {
        // No need to validate that the source format is provided. We will let
        // OOo deal with the detection of the source file format.
        return to(target);
    }
}
