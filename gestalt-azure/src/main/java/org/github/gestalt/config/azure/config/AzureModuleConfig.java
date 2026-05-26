package org.github.gestalt.config.azure.config;

import com.azure.core.credential.TokenCredential;
import com.azure.security.keyvault.secrets.SecretClient;
import com.azure.storage.blob.BlobClient;
import com.azure.storage.common.StorageSharedKeyCredential;
import org.github.gestalt.config.entity.GestaltModuleConfig;

/**
 * Azure specific configuration.
 * You can either specify the keyVaultUri and credential then Gestalt will use defaults to build the SecretClient
 * or you can provide a SecretClient yourself.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class AzureModuleConfig implements GestaltModuleConfig {

    private String keyVaultUri;

    private TokenCredential credential;

    private SecretClient secretClient;

    private BlobClient blobClient;

    private StorageSharedKeyCredential storageSharedKeyCredential;

    AzureModuleConfig() {
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get Vault URI to use for Azure.
     *
     * @return Vault URI to use for Azure.
     */
    public String getKeyVaultUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set Vault URI to use for Azure.
     *
     * @param keyVaultUri Vault URI to use for Azure.
     */
    public void setKeyVaultUri(String keyVaultUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the module config has the credentials.
     *
     * @return If the module config has the credentials.
     */
    public boolean hasCredential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get TokenCredential for Azure Secrets.
     *
     * @return TokenCredential for Azure Secrets
     */
    public TokenCredential getCredential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set TokenCredential for Azure Secrets.
     *
     * @param credential TokenCredential for Azure Secrets
     */
    public void setCredential(TokenCredential credential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return if the secretClient has been set.
     *
     * @return if the secretClient has been set
     */
    public boolean hasSecretsClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * SecretClient to use to communicate with Azure.
     *
     * @return SecretClient to use to communicate with Azure.
     */
    public SecretClient getSecretsClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the SecretClient to use to communicate with Azure.
     * If this is not set, then you must provide the keyVaultUri and credential
     * it will be constructed using defaults.
     *
     * @param secretsClient Set the SecretsManagerClient to use to communicate with Azure.
     */
    public void setSecretsClient(SecretClient secretsClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return if the blobClient has been set.
     *
     * @return if the blobClient has been set
     */
    public boolean hasBlobClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the Blob Client.
     *
     * @return the Blob Client
     */
    public BlobClient getBlobClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the Blob Client.
     *
     * @param blobClient the Blob Client.
     */
    public void setBlobClient(BlobClient blobClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the module has the storageSharedKeyCredential.
     *
     * @return If the module has the storageSharedKeyCredential.
     */
    public boolean hasStorageSharedKeyCredential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the StorageSharedKeyCredential for blob storage.
     *
     * @return the StorageSharedKeyCredential for blob storage
     */
    public StorageSharedKeyCredential getStorageSharedKeyCredential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the StorageSharedKeyCredential for blob storage.
     *
     * @param storageSharedKeyCredential the StorageSharedKeyCredential for blob storage.
     */
    public void setStorageSharedKeyCredential(StorageSharedKeyCredential storageSharedKeyCredential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
