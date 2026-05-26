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
package org.jodconverter.remote.ssl;

import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * Contains the SSL configuration to secure communication with LibreOffice Online.
 */
@SuppressWarnings({ "PMD.ArrayIsStoredDirectly", "PMD.MethodReturnsInternalArray", "PMD.TooManyFields", "PMD.UseVarargs" })
public class SslConfig {

    private boolean enabled = true;

    private String[] ciphers;

    private String[] enabledProtocols;

    private String keyAlias;

    private String keyPassword;

    private String keyStore;

    private String keyStorePassword;

    private String keyStoreType;

    private String keyStoreProvider;

    private String trustStore;

    private String trustStorePassword;

    private String trustStoreType;

    private String trustStoreProvider;

    private String protocol = "TLS";

    private boolean trustAll;

    private boolean verifyHostname = true;

    /**
     * Gets whether SSL support is enabled.
     *
     * @return {@code true} if SSL is enabled; {@code false otherwise}.
     */
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether SSL support is enabled.
     *
     * @param enabled {@code true} if SSL is enabled; {@code false otherwise}.
     */
    public void setEnabled(final boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the supported SSL ciphers.
     *
     * @return The supported SSL ciphers.
     */
    @Nullable
    public String[] getCiphers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the supported SSL ciphers.
     *
     * @param ciphers The supported SSL ciphers.
     */
    public void setCiphers(@Nullable final String[] ciphers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the alias that identifies the key in the key store.
     *
     * @return The alias that identifies the key in the key store.
     */
    @Nullable
    public String getKeyAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the alias that identifies the key in the key store.
     *
     * @param keyAlias The alias that identifies the key in the key store.
     */
    public void setKeyAlias(@Nullable final String keyAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the password used to access the key in the key store.
     *
     * @return The key password.
     */
    @Nullable
    public String getKeyPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the password used to access the key in the key store.
     *
     * @param keyPassword The key password.
     */
    public void setKeyPassword(@Nullable final String keyPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the path to the key store that holds the SSL certificate (typically a jks file).
     *
     * @return The path to the key store.
     */
    @Nullable
    public String getKeyStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the path to the key store that holds the SSL certificate (typically a jks file).
     *
     * @param keyStore The path to the key store.
     */
    public void setKeyStore(@Nullable final String keyStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the password used to load the key store.
     *
     * @return The key store password.
     */
    @Nullable
    public String getKeyStorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the password used to load the key store.
     *
     * @param keyStorePassword The key store password.
     */
    public void setKeyStorePassword(@Nullable final String keyStorePassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the type of the key store.
     *
     * @return The key store type.
     */
    @Nullable
    public String getKeyStoreType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the type of the key store.
     *
     * @param keyStoreType The key store type.
     */
    public void setKeyStoreType(@Nullable final String keyStoreType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the provider for the key store.
     *
     * @return The key store provider.
     */
    @Nullable
    public String getKeyStoreProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the provider for the key store.
     *
     * @param keyStoreProvider The key store provider.
     */
    public void setKeyStoreProvider(@Nullable final String keyStoreProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the enabled SSL protocols.
     *
     * @return The enabled SSL protocols.
     */
    @Nullable
    public String[] getEnabledProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the enabled SSL protocols.
     *
     * @param enabledProtocols The enabled SSL protocols to set.
     */
    public void setEnabledProtocols(@Nullable final String[] enabledProtocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the trust store that holds SSL certificates.
     *
     * @return The path to the trust store.
     */
    @Nullable
    public String getTrustStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the trust store that holds SSL certificates.
     *
     * @param trustStore The path to the trust store.
     */
    public void setTrustStore(@Nullable final String trustStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the password used to load the trust store.
     *
     * @return The trust store password.
     */
    @Nullable
    public String getTrustStorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the password used to load the trust store.
     *
     * @param trustStorePassword The trust store password.
     */
    public void setTrustStorePassword(@Nullable final String trustStorePassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the type of the trust store.
     *
     * @return The trust store type.
     */
    @Nullable
    public String getTrustStoreType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the type of the trust store.
     *
     * @param trustStoreType The trust store type.
     */
    public void setTrustStoreType(@Nullable final String trustStoreType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the provider for the trust store.
     *
     * @return The trust store provider.
     */
    @Nullable
    public String getTrustStoreProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the provider for the trust store.
     *
     * @param trustStoreProvider The trust store provider.
     */
    public void setTrustStoreProvider(@Nullable final String trustStoreProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the SSL protocol to use. If not set, it defaults to TLS.
     *
     * @return The SSL protocol.
     */
    @Nullable
    public String getProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the SSL protocol to use.
     *
     * @param protocol The SSL protocol to use.
     */
    public void setProtocol(@Nullable final String protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether all certificates are trusted (certificate validation becomes disabled). If not
     * set, it defaults to false.
     *
     * @return {@code true} if all certificates are trusted, {@code false} otherwise.
     */
    public boolean isTrustAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether all certificates are trusted (certificate validation becomes disabled).
     *
     * @param trustAll {@code true} to trust all certificates, {@code false} otherwise.
     */
    public void setTrustAll(final boolean trustAll) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets whether hostname should be verified during SSL handshake. If not set, it defaults to true.
     *
     * @return {@code true} if the hostname should be verified, {@code false} otherwise.
     */
    public boolean isVerifyHostname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether hostname should be verified during SSL handshake.
     *
     * @param verifyHostname {@code true} if the hostname should be verified, {@code false} otherwise.
     */
    public void setVerifyHostname(final boolean verifyHostname) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
