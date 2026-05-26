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

import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.jodconverter.core.util.AssertUtils;

/**
 * Contains the required information used to deal with a specific document format.
 */
public final class DocumentFormat {

    private final String name;

    // Be backward compatible. Former json file doesn't support multiple document format extensions.
    @SerializedName(value = "extensions", alternate = { "extension" })
    @JsonAdapter(ExtensionsAdapter.class)
    private final List<String> extensions;

    private final String mediaType;

    private final DocumentFamily inputFamily;

    private final Map<String, Object> loadProperties;

    // Be backward compatible. storePropertiesByFamily has been renamed storeProperties
    @SerializedName(value = "storeProperties", alternate = { "storePropertiesByFamily" })
    private final Map<DocumentFamily, Map<String, Object>> storeProperties;

    /**
     * Special adapter used to support backward compatibility when loading a document format JSON
     * file. The former JSON file doesn't support multiple document format extensions.
     */
    private static class ExtensionsAdapter implements JsonDeserializer<List<String>> {

        @Override
        public List<String> deserialize(final JsonElement json, final Type type, final JsonDeserializationContext cxt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Instance creator used to avoid a runtime exception with java17 (see #408)
     */
    /* default */
    static class DocumentFormatInstanceCreator implements InstanceCreator<DocumentFormat> {

        @Override
        public DocumentFormat createInstance(final Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Creates a new builder instance.
     *
     * @return A new builder instance.
     */
    @NonNull
    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new builder instance from the specified format.
     *
     * @param sourceFormat The source document format.
     * @return A new builder instance.
     */
    @NonNull
    public static Builder builder(@NonNull final DocumentFormat sourceFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new modifiable {@link DocumentFormat} from the specified format.
     *
     * @param sourceFormat The source document format.
     * @return A {@link DocumentFormat}, which will be modifiable, unlike the default document formats
     *     are.
     */
    @NonNull
    public static DocumentFormat copy(@NonNull final DocumentFormat sourceFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new unmodifiable {@link DocumentFormat} from the specified format.
     *
     * @param sourceFormat The source document format.
     * @return A {@link DocumentFormat}, which will be unmodifiable, like the default document formats
     *     are.
     */
    @NonNull
    public static DocumentFormat unmodifiableCopy(@NonNull final DocumentFormat sourceFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Empty constructor used by the instance creator (needed for Gson with Java 17+). See: <a
     * href="https://github.com/jodconverter/jodconverter/issues/408">Issue 408</a>.
     */
    private DocumentFormat() {
        this.name = null;
        this.extensions = null;
        this.mediaType = null;
        this.inputFamily = null;
        this.loadProperties = null;
        this.storeProperties = null;
    }

    /**
     * Creates a new read-only document format with the specified name, extension and mime-type.
     *
     * @param name The name of the format.
     * @param extensions The file name extensions of the format.
     * @param mediaType The media type (mime type) of the format.
     * @param inputFamily The input {@link DocumentFamily} of the document.
     * @param loadProperties The properties required to load(open) a document of this format.
     * @param storeProperties The properties required to store(save) a document of this format to a
     *     document of another family.
     * @param unmodifiable {@code true} if the created document format cannot be modified after
     *     creation, {@code false} otherwise.
     */
    private DocumentFormat(final String name, final Collection<String> extensions, final String mediaType, final DocumentFamily inputFamily, final Map<String, Object> loadProperties, final Map<DocumentFamily, Map<String, Object>> storeProperties, final boolean unmodifiable) {
        checkName(name);
        AssertUtils.notNull(extensions, "extensions must not be null");
        AssertUtils.notBlank(mediaType, "mediaType must not be null nor blank");
        this.name = name;
        this.extensions = new ArrayList<>(extensions);
        this.mediaType = mediaType;
        this.inputFamily = inputFamily;
        if (loadProperties == null) {
            this.loadProperties = null;
        } else {
            this.loadProperties = unmodifiable ? Collections.unmodifiableMap(new HashMap<>(loadProperties)) : new HashMap<>(loadProperties);
        }
        if (storeProperties == null) {
            this.storeProperties = null;
        } else {
            final Map<DocumentFamily, Map<String, Object>> familyMap = new EnumMap<>(DocumentFamily.class);
            storeProperties.forEach((family, props) -> familyMap.put(family, unmodifiable ? Collections.unmodifiableMap(new HashMap<>(props)) : new HashMap<>(props)));
            this.storeProperties = unmodifiable ? Collections.unmodifiableMap(familyMap) : familyMap;
        }
    }

    /**
     * Gets the extension associated with the document format. It will return the same extension as
     * {@code #getExtensions().get(0)}.
     *
     * @return A string that represents an extension.
     */
    @NonNull
    public String getExtension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the file name extensions of the document format.
     *
     * @return A list of string that represents the extensions.
     */
    @NonNull
    public List<@NonNull String> getExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the input DocumentFamily of the document format.
     *
     * @return The input DocumentFamily of the document format.
     */
    @Nullable
    public DocumentFamily getInputFamily() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the properties required to load(open) a document of this format.
     *
     * @return A map containing the properties to apply when loading a document of this format.
     */
    @Nullable
    public Map<@NonNull String, @NonNull Object> getLoadProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the media (mime) type of the format.
     *
     * @return A string that represents the media type.
     */
    @NonNull
    public String getMediaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the name of the format.
     *
     * @return A string that represents the name of the format.
     */
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the properties required to store(save) a document of this format to a document of
     * supported families.
     *
     * @return A DocumentFamily/Map pair containing the properties to apply when storing a document of
     *     this format, by DocumentFamily.
     */
    @Nullable
    public Map<@NonNull DocumentFamily, @NonNull Map<@NonNull String, @NonNull Object>> getStoreProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the properties required to store(save) a document to this format from a document of the
     * specified family.
     *
     * @param family The DocumentFamily for which the properties are get.
     * @return A map containing the properties to apply when storing a document to this format.
     */
    @Nullable
    public Map<@NonNull String, @NonNull Object> getStoreProperties(@NonNull final DocumentFamily family) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for constructing a {@link DocumentFormat}.
     *
     * @see DocumentFormat
     */
    public static final class Builder {

        private String name;

        private Set<String> extensions;

        private String mediaType;

        private DocumentFamily inputFamily;

        private Map<String, Object> loadProperties;

        private Map<DocumentFamily, Map<String, Object>> storeProperties;

        private boolean unmodifiable = true;

        // Private constructor so only DocumentFormat can initialize an instance of this builder.
        private Builder() {
            super();
        }

        /**
         * Creates the converter specified by this builder.
         *
         * @return The converter that is specified by this builder.
         */
        @NonNull
        public DocumentFormat build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Initializes the builder by copying the properties of the specified document format.
         *
         * @param sourceFormat The source document format; cannot be null.
         * @return This builder instance.
         */
        @NonNull
        public Builder from(@NonNull final DocumentFormat sourceFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specifies the extension associated with the document format.
         *
         * @param extension The extension; cannot be null.
         * @return This builder instance.
         */
        @NonNull
        public Builder extension(@NonNull final String extension) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specifies the input (when a document is loaded) DocumentFamily associated with the document
         * format.
         *
         * @param inputFamily The DocumentFamily; may be null.
         * @return This builder instance.
         */
        @NonNull
        public Builder inputFamily(@Nullable final DocumentFamily inputFamily) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a property to the builder that will be applied when loading (open) a document of this
         * format.
         *
         * @param name The property name; cannot be null.
         * @param value The property value; may be null. If null, it will REMOVE the property from the
         *     map.
         * @return This builder instance.
         */
        @NonNull
        public Builder loadProperty(@NonNull final String name, @Nullable final Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the {@code FilterName} property to the builder that will be applied when loading (open)
         * a document of this format.
         *
         * <p>See <a
         * href="https://help.libreoffice.org/7.4/en-US/text/shared/guide/convertfilters.html?&DbPAR=SHARED&System=WIN">File
         * Conversion Filter Names</a>
         *
         * @param value The {@code FilterName} value; may be null. If null, it will REMOVE the {@code
         *     FilterName} from the map.
         * @return This builder instance.
         */
        @NonNull
        public Builder loadFilterName(@Nullable final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the {@code FilterOptions} property to the builder that will be applied when loading
         * (open) a document of this format.
         *
         * @param value The {@code FilterOptions} value; may be null. If null, it will REMOVE the {@code
         *     FilterName} from the map.
         * @return This builder instance.
         */
        @NonNull
        public Builder loadFilterOptions(@Nullable final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specifies the media (mime) type of the document format.
         *
         * @param mediaType A string that represents the media type; cannot be null.
         * @return This builder instance.
         */
        @NonNull
        public Builder mediaType(@NonNull final String mediaType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specifies the name of the document format.
         *
         * @param name The name of the document format; cannot be null.
         * @return This builder instance.
         */
        @NonNull
        public Builder name(@NonNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specifies whether the document format is unmodifiable after creation. Default to {@code
         * true}.
         *
         * @param unmodifiable {@code true} if the created document format cannot be modified after
         *     creation, {@code false} otherwise.
         * @return This builder instance.
         */
        @NonNull
        public Builder unmodifiable(final boolean unmodifiable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a property to the builder that will be applied when storing (save) a document to this
         * format from a document of the specified family.
         *
         * @param documentFamily The document family of the source (loaded) document; cannot be null.
         * @param name The property name; cannot be null.
         * @param value The property value; may be null. If null, it will REMOVE the property from the
         *     map.
         * @return This builder instance.
         */
        @NonNull
        public Builder storeProperty(@NonNull final DocumentFamily documentFamily, @NonNull final String name, @Nullable final Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Builder removeStoreProperty(final DocumentFamily documentFamily, final String name) {
            // Remove the property if the value is null.
            if (storeProperties != null) {
                final Map<String, Object> props = storeProperties.get(documentFamily);
                if (props != null) {
                    props.remove(name);
                    if (props.isEmpty()) {
                        storeProperties.remove(documentFamily);
                    }
                    if (storeProperties.isEmpty()) {
                        storeProperties = null;
                    }
                }
            }
            return this;
        }

        /**
         * Sets the {@code FilterName} property that will be applied when storing (save) a document to
         * this format from a document of the specified family.
         *
         * <p>See <a
         * href="https://help.libreoffice.org/7.4/en-US/text/shared/guide/convertfilters.html?&DbPAR=SHARED&System=WIN">File
         * Conversion Filter Names</a>
         *
         * @param documentFamily The document family of the source (loaded) document; cannot be null.
         * @param value The {@code FilterName} value, may be null. If null, it will REMOVE the property
         *     from the map.
         * @return This builder instance.
         */
        @NonNull
        public Builder storeFilterName(@NonNull final DocumentFamily documentFamily, @Nullable final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the {@code FilterOptions} property that will be applied when storing (save) a document
         * to this format from a document of the specified family.
         *
         * @param documentFamily The document family of the source (loaded) document; cannot be null.
         * @param value The {@code FilterOptions} value, may be null. If null, it will REMOVE the
         *     property from the map.
         * @return This builder instance.
         */
        @NonNull
        public Builder storeFilterOptions(@NonNull final DocumentFamily documentFamily, @Nullable final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static void checkName(final String name) {
        AssertUtils.notBlank(name, "name must not be null nor blank");
    }
}
