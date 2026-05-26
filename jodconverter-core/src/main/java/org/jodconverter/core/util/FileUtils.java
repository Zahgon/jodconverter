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

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Comparator;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * Contains files helper functions.
 */
public final class FileUtils {

    private static final char UNIX_SEPARATOR = '/';

    private static final char WINDOWS_SEPARATOR = '\\';

    //  private static int lastIndexOfSeparator(final @NonNull String filename) {
    //
    //    final int idx = filename.lastIndexOf(UNIX_SEPARATOR);
    //    if (idx == -1) {
    //      return filename.lastIndexOf(WINDOWS_SEPARATOR);
    //    }
    //    return idx;
    //  }
    private static boolean endsWithSeparator(@NonNull final String filename) {
        if (filename.isEmpty()) {
            return false;
        }
        final char lastChar = filename.charAt(filename.length() - 1);
        return lastChar == UNIX_SEPARATOR || lastChar == WINDOWS_SEPARATOR;
    }

    /**
     * Copies a file to another path, preserving the last modified date.
     *
     * @param srcFile An existing file to copy, must not be {@code null}.
     * @param destFile The target file, must not be {@code null}.
     * @param options Options specifying how the copy should be done.
     * @throws IOException If an IO error occurs.
     */
    @SuppressWarnings("ResultOfMethodCallIgnored")
    public static void copyFile(@NonNull final File srcFile, @NonNull final File destFile, @Nullable final CopyOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copies a file to a directory, preserving the last modified date.
     *
     * @param srcFile An existing file to copy, must not be {@code null}.
     * @param destDir The directory to place the copy in, must not be {@code null}.
     * @param options Options specifying how the copy should be done.
     * @throws IOException If an IO error occurs.
     */
    @SuppressWarnings("ResultOfMethodCallIgnored")
    public static void copyFileToDirectory(@NonNull final File srcFile, @NonNull final File destDir, @Nullable final CopyOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Copies a directory recursively, preserving the files last modified date.
     *
     * @param srcDir An existing directory to copy, must not be {@code null}.
     * @param destDir The target directory, must not be {@code null}.
     * @param options Options specifying how the copy should be done.
     * @throws IOException If an IO error occurs.
     */
    public static void copyDirectory(@NonNull final File srcDir, @NonNull final File destDir, @Nullable final CopyOption... options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Deletes a file. If file is a directory, delete it and all subdirectories.
     *
     * @param file File or directory to delete, can be {@code null}.
     * @return {@code true} If the file or directory was deleted, {@code false} otherwise. The file or
     *     directory is considered deleted if it exists entering the function and if it does not exist
     *     when the function ends, meaning that a {@code null} input file or a file that does not
     *     exist will return {@code false}.
     * @throws IOException If an IO error occurs.
     */
    public static boolean delete(@Nullable final File file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Deletes a file, never throwing an exception. If file is a directory, delete it and all
     * subdirectories.
     *
     * @param file File or directory to delete, can be {@code null}.
     * @return {@code true} If the file or directory is deleted, {@code false} otherwise.
     */
    public static boolean deleteQuietly(@Nullable final File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the name minus the path and extension from a full filename. The text after the last
     * forward or backslash and before the last dot is returned.
     *
     * @param filename The filename to query, may be {@code null}.
     * @return The name of the file without the path and extension, or an empty string if none exists.
     */
    @Nullable
    public static String getBaseName(@Nullable final String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the file extension from a full filename. The text after the last dot is returned.
     *
     * @param filename The filename to query, may be {@code null}.
     * @return The extension of the file, or an empty string if none exists.
     */
    @Nullable
    public static String getExtension(@Nullable final String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the name minus the path from a full filename. The text after the last forward or backslash
     * is returned.
     *
     * @param filename The filename to query, may be {@code null}.
     * @return The name of the file without the path, or an empty string if none exists.
     */
    @Nullable
    public static String getName(@Nullable final String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the contents of a file into a String.
     *
     * @param file The file to read, must not be {@code null}.
     * @param encoding The encoding to use, must not be {@code null}.
     * @return the file contents, never {@code null}.
     * @throws IOException If an IO error occurs.
     */
    @NonNull
    public static String readFileToString(@NonNull final File file, @NonNull final Charset encoding) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Suppresses default constructor, ensuring non-instantiability.
    private FileUtils() {
        throw new AssertionError("Utility class must not be instantiated");
    }

    /**
     * Visitor that helps copy a directory recursively.
     */
    private static class CopyDir extends SimpleFileVisitor<Path> {

        private final Path sourceDir;

        private final Path targetDir;

        private final CopyOption[] options;

        /* default */
        CopyDir(final Path sourceDir, final Path targetDir, final CopyOption... options) {
            super();
            this.sourceDir = sourceDir;
            this.targetDir = targetDir;
            this.options = options;
        }

        @Override
        @SuppressWarnings("ResultOfMethodCallIgnored")
        public FileVisitResult visitFile(final Path file, final BasicFileAttributes attributes) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public FileVisitResult preVisitDirectory(final Path dir, final BasicFileAttributes attributes) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
