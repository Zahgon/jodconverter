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
package org.jodconverter.local.office.utils;

import java.util.Optional;
import com.sun.star.lang.XComponent;
import com.sun.star.lang.XMultiServiceFactory;
import com.sun.star.uno.XComponentContext;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.jodconverter.core.util.AssertUtils;

/**
 * A collection of utility functions to make Office easier to use.
 *
 * <p>Inspired by the work of Dr. Andrew Davison from the website <a
 * href="http://fivedots.coe.psu.ac.th/~ad/jlop">Java LibreOffice Programming</a>.
 */
public final class // NOPMD - Disable utility class name rule violation
Lo {

    // Document types service names.
    // See here for document hierarchy:
    // https://api.libreoffice.org/docs/idl/ref/servicecom_1_1sun_1_1star_1_1document_1_1OfficeDocument.html
    // NOTE: a GenericTextDocument is either a TextDocument, a WebDocument, or a GlobalDocument
    // but this further distinction doesn't seem to matter for conversions
    // public static final String WRITER_SERVICE = "com.sun.star.text.TextDocument";
    public static final String WRITER_SERVICE = "com.sun.star.text.GenericTextDocument";

    public static final String WEB_SERVICE = "com.sun.star.text.WebDocument";

    public static final String CALC_SERVICE = "com.sun.star.sheet.SpreadsheetDocument";

    public static final String DRAW_SERVICE = "com.sun.star.drawing.DrawingDocument";

    public static final String IMPRESS_SERVICE = "com.sun.star.presentation.PresentationDocument";

    /**
     * Queries the given UNO object for the given Java class (which must represent a UNO interface
     * type).
     *
     * @param <T> The requested UNO interface type.
     * @param type A Java class representing a UNO interface type; cannot be {@code null}.
     * @param object A reference to any Java object representing (a facet of) a UNO object; cannot be
     *     {@code null}.
     * @return A reference to the requested UNO interface type.
     * @see UnoRuntime#queryInterface(Class, Object)
     */
    @NonNull
    public static <T> T qi(@NonNull final Class<T> type, @NonNull final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Queries the given UNO object for the given Java class (which must represent a UNO interface
     * type).
     *
     * @param <T> the requested UNO interface type.
     * @param type A Java class representing a UNO interface type; may be {@code null}.
     * @param object A reference to any Java object representing (a facet of) a UNO object; may be
     *     {@code null}.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @see UnoRuntime#queryInterface(Class, Object)
     */
    @NonNull
    public static <T> Optional<T> qiOptional(@NonNull final Class<T> type, @NonNull final Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the XMultiServiceFactory for the given component.
     *
     * @param component The component.
     * @return The service factory.
     */
    @NonNull
    public static XMultiServiceFactory getServiceFactory(@NonNull final XComponent component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given
     * XComponent and 'old' XMultiServiceFactory, so a document must have been already loaded/created.
     *
     * @param <T> The requested UNO interface type.
     * @param component The component.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     */
    @NonNull
    public static <T> T createInstance(@NonNull final XComponent component, @NonNull final Class<T> type, @NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given 'old'
     * XMultiServiceFactory, so a document must have been already loaded/created.
     *
     * @param <T> The requested UNO interface type.
     * @param factory The service factory.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     */
    @NonNull
    public static <T> T createInstance(@NonNull final XMultiServiceFactory factory, @NonNull final Class<T> type, @NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given
     * XComponentContext and 'new' XMultiComponentFactory so only a bridge to office is needed.
     *
     * @param <T> The requested UNO interface type.
     * @param context The component context.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     */
    @Nullable
    public static <T> T createInstance(@NonNull final XComponentContext context, @NonNull final Class<T> type, @NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given
     * XComponent and 'old' XMultiServiceFactory, so a document must have been already loaded/created.
     *
     * @param <T> The requested UNO interface type.
     * @param component The component.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     * @deprecated Use {@link #createInstance(XComponent, Class, String)} instead.
     */
    @NonNull
    public static <T> T createInstanceMSF(@NonNull final XComponent component, @NonNull final Class<T> type, @NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given 'old'
     * XMultiServiceFactory, so a document must have been already loaded/created.
     *
     * @param <T> The requested UNO interface type.
     * @param factory The service factory.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     * @deprecated Use {@link #createInstance(XMultiServiceFactory, Class, String)} instead.
     */
    @NonNull
    public static <T> T createInstanceMSF(@NonNull final XMultiServiceFactory factory, @NonNull final Class<T> type, @NonNull final String serviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an interface object of the given class from the given named service; uses given
     * XComponentContext and 'new' XMultiComponentFactory so only a bridge to office is needed.
     *
     * @param <T> The requested UNO interface type.
     * @param context The component context.
     * @param type A Java class representing a UNO interface type.
     * @param serviceName The service name.
     * @return A reference to the requested UNO interface type if available, otherwise {@code null}.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     * @deprecated Use {@link #createInstance(XComponentContext, Class, String)} instead.
     */
    @Deprecated
    @Nullable
    public static <T> T createInstanceMCF(@NonNull final XComponentContext context, @NonNull final Class<T> type, @NonNull final String serviceName) {
        return createInstance(context, type, serviceName);
    }

    // Suppresses default constructor, ensuring non-instantiability.
    private Lo() {
        throw new AssertionError("Utility class must not be instantiated");
    }
}
