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
package org.jodconverter.cli;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.PrintWriter;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOCase;
import org.apache.commons.io.filefilter.WildcardFileFilter;
import org.jodconverter.core.DocumentConverter;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.util.AssertUtils;
import org.jodconverter.core.util.StringUtils;

/**
 * Converts document(s) according to the command line given to the {@link Convert} class.
 *
 * @see Convert
 */
public final class CliConverter {

    private final PrintWriter out;

    private final DocumentConverter converter;

    /**
     * Creates a new instance of the class that will use the specified manager.
     *
     * @param converter The converter responsible for the conversion.
     */
    public CliConverter(final DocumentConverter converter) {
        this.out = new PrintWriter(System.out);
        this.converter = converter;
    }

    /**
     * Converts the specified files into the specified format.
     *
     * @param filenames An array containing the filenames of the files to convert.
     * @param outputFormat The output format to convert to files to.
     * @param outputDirPath The directory where to create a converted file. If null, a converted file
     *     will be created in the same directory as the input file.
     * @param overwrite Indicates whether an output file that already exists must be overwritten.
     * @throws org.jodconverter.core.office.OfficeException If an error occurs while converting the
     *     files.
     */
    public void convert(final String[] filenames, final String outputFormat, final String outputDirPath, final boolean overwrite) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the specified files. The output formats are generated from the output filenames.
     *
     * @param inputFilenames An array containing the filenames of the files to convert.
     * @param outputFilenames An array containing the output filenames to convert into.
     * @param outputDirPath The directory where to create a converted file if not specified in the
     *     output filename. If null and the directory is not specified in the output filename, a
     *     converted file will be created into the same directory as the input files.
     * @param overwrite Indicates whether an output file that already exists must be overwritten.
     * @throws org.jodconverter.core.office.OfficeException If an error occurs while converting the
     *     files.
     */
    public void convert(final String[] inputFilenames, final String[] outputFilenames, final String outputDirPath, final boolean overwrite) throws OfficeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void convert(final File inputFile, final File outputFile) throws OfficeException {
        printInfo("Converting '%s' to '%s'", inputFile, outputFile);
        converter.convert(inputFile).to(outputFile).execute();
    }

    private void convertFile(final File inputFile, final File outputDir, final String outputFilename, final boolean overwrite) throws OfficeException {
        // First validate the input file is a valid source file
        if (validateInputFile(inputFile)) {
            // Create output file instance and validate that it is a valid target
            final File outputFile = new File(outputDir, outputFilename);
            if (validateOutputFile(inputFile, outputFile, overwrite)) {
                // We can now convert the document
                convert(inputFile, outputFile);
            }
        }
    }

    private void convertFiles(final File inputDir, final String filename, final File outputDir, final String outputFormat, final boolean overwrite) throws OfficeException {
        final String wildcard = FilenameUtils.getBaseName(filename);
        final File[] files = inputDir.listFiles((FileFilter) WildcardFileFilter.builder().setWildcards(wildcard).setIoCase(IOCase.INSENSITIVE).get());
        if (files != null) {
            for (final File file : files) {
                // Convert the file
                convertFile(file, outputDir == null ? inputDir : outputDir, FilenameUtils.getBaseName(file.getName()) + "." + outputFormat, overwrite);
            }
        }
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    private void prepareOutputDir(final File outputDir) throws OfficeException {
        if (outputDir != null) {
            try {
                if (outputDir.exists()) {
                    if (outputDir.isFile()) {
                        throw new IOException("Invalid output directory '" + outputDir + "' that exists but is a file");
                    }
                    if (!outputDir.canWrite()) {
                        throw new IOException("Invalid output directory '" + outputDir + "' that cannot be written to");
                    }
                } else {
                    // Create the output directory
                    outputDir.mkdirs();
                }
            } catch (IOException ex) {
                throw new OfficeException("Could not prepare the output directory", ex);
            }
        }
    }

    private void printInfo(final String message, final Object... values) {
        out.println(String.format(message, values));
        out.flush();
    }

    private boolean validateInputFile(final File inputFile) {
        if (inputFile.exists()) {
            if (inputFile.isDirectory()) {
                printInfo("Skipping file '%s' that exists but is a directory", inputFile);
                return false;
            }
            if (!inputFile.canRead()) {
                printInfo("Skipping file '%s' that cannot be read", inputFile);
                return false;
            }
        } else {
            printInfo("Skipping file '%s' that does not exist", inputFile);
            return false;
        }
        return true;
    }

    private boolean validateOutputFile(final File inputFile, final File outputFile, final boolean overwrite) {
        if (outputFile.exists()) {
            if (outputFile.isDirectory()) {
                printInfo("Skipping file '%s' because the output file '%s' already exists and is a directory", inputFile, outputFile);
                return false;
            }
            if (!overwrite) {
                printInfo("Skipping file '%s' because the output file '%s' already exists and the " + "overwrite switch is off", inputFile, outputFile);
                return false;
            }
            if (!outputFile.delete()) {
                printInfo("Skipping file '%s' because the output file '%s' already exists and cannot be deleted", inputFile, outputFile);
                return false;
            }
        }
        return true;
    }
}
