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
package org.jodconverter.core.util;

import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * Contains string helper functions.
 */
public final class StringUtils {

    /**
     * Appends the suffix to the end of the string if the string does not already end with the suffix.
     *
     * @param str The string.
     * @param suffix The suffix to append to the end of the string.
     * @return A new String if suffix was appended, the same string otherwise.
     */
    @Nullable
    public static String appendIfMissing(@Nullable final String str, @Nullable final String suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if a string ends with any of the provided case-sensitive suffixes.
     *
     * @param str The string to check, may be null.
     * @param searchStrings The case-sensitive string to find, may be empty or contain {@code null}.
     * @return {@code true} if the input string is {@code null} AND no {@code searchStrings} are
     *     provided, or the input str ends in any of the provided case-sensitive {@code
     *     searchStrings}.
     */
    public static boolean endsWithAny(@Nullable final String str, @Nullable final String... searchStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether the specified string is {@code null} or empty.
     *
     * @param str The string to check.
     * @return {@code true} if the given string is {@code null} or empty; false otherwise.
     */
    public static boolean isEmpty(@Nullable final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether the specified string is not {@code null} nor empty.
     *
     * @param str The string to check.
     * @return {@code true} if the given string is nor {@code null} nor empty; false otherwise.
     */
    public static boolean isNotEmpty(@Nullable final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether the specified string is {@code null}, empty or blank (only whitespace).
     *
     * @param str The string to check.
     * @return {@code true} if the given string is {@code null}, empty or blank (only whitespace);
     *     false otherwise.
     */
    public static boolean isBlank(@Nullable final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether the specified string is not {@code null}, empty or blank (only whitespace).
     *
     * @param str The string to check.
     * @return {@code true} if the given string is not {@code null}, empty or blank (only whitespace);
     *     false otherwise.
     */
    public static boolean isNotBlank(@Nullable final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Suppresses default constructor, ensuring non-instantiability.
    private StringUtils() {
        throw new AssertionError("Utility class must not be instantiated");
    }
}
