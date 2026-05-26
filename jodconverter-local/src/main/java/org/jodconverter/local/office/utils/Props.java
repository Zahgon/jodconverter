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

import com.sun.star.beans.PropertyValue;
import com.sun.star.beans.XPropertySet;
import org.checkerframework.checker.nullness.qual.NonNull;

/**
 * A collection of utility functions to make Office properties easier to use.
 *
 * <p>Inspired by the work of Dr. Andrew Davison from the website <a
 * href="http://fivedots.coe.psu.ac.th/~ad/jlop">Java LibreOffice Programming</a>.
 */
public final class // NOPMD - Disable utility class name rule violation
Props {

    // private static final Logger LOGGER = LoggerFactory.getLogger(Props.class);
    /**
     * Gets a property value from the properties of the specified object.
     *
     * @param obj The object from which a property is get.
     * @param propName The property name to get.
     * @return The property value, or null if the property could not be retrieved.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     */
    @NonNull
    public static Object getProperty(@NonNull final Object obj, @NonNull final String propName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a property value from the specified properties.
     *
     * @param props The {@link XPropertySet} from which a property is get.
     * @param propName The property name to get.
     * @return The property value, or null if the property could not be retrieved.
     * @throws WrappedUnoException If an UNO exception occurs. The UNO exception will be the cause of
     *     the {@link WrappedUnoException}.
     */
    @NonNull
    public static Object getProperty(@NonNull final XPropertySet props, @NonNull final String propName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a {@code PropertyValue} with the specified name and value.
     *
     * @param name The property name.
     * @param value The property value.
     * @return The created {@code PropertyValue}.
     */
    @NonNull
    public static PropertyValue makeProperty(@NonNull final String name, @NonNull final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an array of {@link PropertyValue} with a single property using the specified property
     * name and value.
     *
     * @param name The property name.
     * @param value The property value.
     * @return An array of size 1.
     */
    @NonNull
    public static PropertyValue[] makeProperties(@NonNull final String name, @NonNull final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an array of {@link PropertyValue} with 2 properties using the specified property names
     * and values.
     *
     * @param name1 The first property name.
     * @param value1 The first property value.
     * @param name2 The second property name.
     * @param value2 The second property value.
     * @return An array of size 2.
     */
    @NonNull
    public static PropertyValue[] makeProperties(@NonNull final String name1, @NonNull final Object value1, @NonNull final String name2, @NonNull final Object value2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an array of {@link PropertyValue} with properties using the specified property names
     * and values.
     *
     * @param names The property names.
     * @param values The property values.
     * @return An array of properties.
     */
    @NonNull
    public static PropertyValue[] makeProperties(@NonNull final String[] names, @NonNull final Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Suppresses default constructor, ensuring non-instantiability.
    private Props() {
        throw new AssertionError("Utility class must not be instantiated");
    }
}
