package org.github.gestalt.config.azure.blob;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobClientBuilder;
import com.azure.storage.common.StorageSharedKeyCredential;
import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.source.ConfigSourcePackage;
import java.util.Objects;

/**
 * ConfigSourceBuilder for the Azure Blob storage Config Source.
 *
 * <p>Create a BlobConfigSource to load a config from S3.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class BlobConfigSourceBuilder extends SourceBuilder<BlobConfigSourceBuilder, BlobConfigSource> {

    private BlobClient blobClient;

    private StorageSharedKeyCredential credential;

    private String endpoint;

    private String containerName;

    private String blobName;

    /**
     * private constructor, use the builder method.
     */
    private BlobConfigSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static BlobConfigSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the BlobClient you wish to use, this will override all other fields. We dont need to build a BlobClient if it is provided.
     *
     * @param blobClient BlobClient used for BlobConfigSource
     * @return the builder
     */
    public BlobConfigSourceBuilder setBlobClient(BlobClient blobClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the credentials used to communicate with the Azure Blob Storage.
     *
     * @param credential the credentials used to communicate with the Azure Blob Storage
     * @return the builder
     */
    public BlobConfigSourceBuilder setCredential(StorageSharedKeyCredential credential) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Set the endpoint to communicate with the Azure Blob Storage.
     *
     * @param endpoint endpoint to communicate with the Azure Blob Storage
     * @return the builder
     */
    public BlobConfigSourceBuilder setEndpoint(String endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the container name for the Azure Blob Storage.
     *
     * @param containerName the container name for the Azure Blob Storage.
     * @return the builder
     */
    public BlobConfigSourceBuilder setContainerName(String containerName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the specific blob name to load into the BlobConfigSource.
     *
     * @param blobName specific blob name to load into the BlobConfigSource.
     * @return the builder
     */
    public BlobConfigSourceBuilder setBlobName(String blobName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the BlobConfigSource.
     *
     * @return the BlobConfigSource
     * @throws GestaltException any exceptions while building the BlobConfigSource
     */
    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
