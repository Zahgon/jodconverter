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
package org.jodconverter.boot.autoconfigure;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.jodconverter.remote.ssl.SslConfig;

/**
 * Configuration class for JODConverter Remote.
 */
@ConfigurationProperties("jodconverter.remote")
@SuppressWarnings({ "PMD.ArrayIsStoredDirectly", "PMD.ExcessivePublicCount", "PMD.MethodReturnsInternalArray", "PMD.TooManyFields", "PMD.UseVarargs" })
public class JodConverterRemoteProperties {

    /**
     * Enable JODConverter Remote.
     */
    private boolean enabled;

    /**
     * The URL to the LibreOffice Online server.
     */
    private String url;

    /**
     * The timeout in milliseconds until a connection is established. A timeout value of zero is
     * interpreted as an infinite timeout. A negative value is interpreted as undefined (system
     * default).
     */
    private long connectTimeout = 30_000L;

    /**
     * The socket timeout in milliseconds, which is the timeout for waiting for data or, put
     * differently, a maximum period inactivity between two consecutive data packets. A timeout value
     * of zero is interpreted as an infinite timeout. A negative value is interpreted as undefined
     * (system default).
     */
    private long socketTimeout = 60_000L;

    /**
     * Pool size of the manager.
     */
    private int poolSize = 1;

    /**
     * Directory where temporary files will be created. If not set, it defaults to the system
     * temporary directory as specified by the java.io.tmpdir system property.
     */
    private String workingDir;

    /**
     * Maximum living time of a task in the conversion queue. The task will be removed from the queue
     * if the waiting time is longer than this timeout.
     */
    private long taskQueueTimeout = 30_000L;

    /**
     * Maximum time allowed to process a task. If the processing time of a task is longer than this
     * timeout, this task will be aborted and the next task is processed.
     */
    private long taskExecutionTimeout = 120_000L;

    @NestedConfigurationProperty
    private SslProperties ssl;

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnabled(final boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUrl(@Nullable final String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getConnectTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectTimeout(final long connectTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSocketTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSocketTimeout(final long socketTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPoolSize(final int poolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getWorkingDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWorkingDir(@Nullable final String workingDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTaskQueueTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskQueueTimeout(final long taskQueueTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTaskExecutionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTaskExecutionTimeout(final long taskExecutionTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public SslProperties getSsl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSsl(@Nullable final SslProperties ssl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Contains the SSL configuration to secure communication with LibreOffice Online.
     */
    public static class SslProperties {

        /**
         * Enable SSL support.
         */
        private boolean enabled = true;

        /**
         * Supported SSL ciphers.
         */
        private String[] ciphers;

        /**
         * Enabled SSL protocols.
         */
        private String[] enabledProtocols;

        /**
         * Alias that identifies the key in the key store.
         */
        private String keyAlias;

        /**
         * Password used to access the key in the key store.
         */
        private String keyPassword;

        /**
         * Path to the key store that holds the SSL certificate (typically a jks file).
         */
        private String keyStore;

        /**
         * Password used to access the key store.
         */
        private String keyStorePassword;

        /**
         * Type of the key store.
         */
        private String keyStoreType;

        /**
         * Provider for the key store.
         */
        private String keyStoreProvider;

        /**
         * Trust store that holds SSL certificates.
         */
        private String trustStore;

        /**
         * Password used to access the trust store.
         */
        private String trustStorePassword;

        /**
         * Type of the trust store.
         */
        private String trustStoreType;

        /**
         * Provider for the trust store.
         */
        private String trustStoreProvider;

        /**
         * SSL protocol to use.
         */
        private String protocol = "TLS";

        /**
         * Indicates if all certificates are trusted (certificate validation becomes disabled).
         */
        private boolean trustAll = true;

        /**
         * Enable hostname verification during SSL handshake.
         */
        private boolean verifyHostname = true;

        public boolean isEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEnabled(final boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String[] getCiphers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCiphers(@Nullable final String[] ciphers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyAlias(@Nullable final String keyAlias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyPassword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyPassword(@Nullable final String keyPassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyStore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyStore(@Nullable final String keyStore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyStorePassword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyStorePassword(@Nullable final String keyStorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyStoreType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyStoreType(@Nullable final String keyStoreType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getKeyStoreProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setKeyStoreProvider(@Nullable final String keyStoreProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String[] getEnabledProtocols() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEnabledProtocols(@Nullable final String[] enabledProtocols) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getTrustStore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTrustStore(@Nullable final String trustStore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getTrustStorePassword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTrustStorePassword(@Nullable final String trustStorePassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getTrustStoreType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTrustStoreType(@Nullable final String trustStoreType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getTrustStoreProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTrustStoreProvider(@Nullable final String trustStoreProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        public String getProtocol() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setProtocol(@Nullable final String protocol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isTrustAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTrustAll(final boolean trustAll) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isVerifyHostname() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setVerifyHostname(final boolean verifyHostname) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a {@link org.jodconverter.remote.ssl.SslConfig} instance from this {@link
         * org.jodconverter.boot.autoconfigure.JodConverterRemoteProperties}.
         *
         * @return The created {@link org.jodconverter.remote.ssl.SslConfig}.
         */
        @NonNull
        public SslConfig sslConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
