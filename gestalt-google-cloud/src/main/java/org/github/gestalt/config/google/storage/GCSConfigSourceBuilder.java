package org.github.gestalt.config.google.storage;

import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.source.ConfigSourcePackage;

/**
 * ConfigSourceBuilder for the GCS Config Source.
 *
 * <p>Create a GCSConfigSource to load a config from a GCS Storage.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class GCSConfigSourceBuilder extends SourceBuilder<GCSConfigSourceBuilder, GCSConfigSource> {

    private Storage storage = StorageOptions.getDefaultInstance().getService();

    private String objectName;

    private String bucketName;

    /**
     * private constructor, use the builder method.
     */
    private GCSConfigSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static GCSConfigSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the GCS Storage client.
     *
     * @return the GCS Storage client
     */
    public Storage getStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the GCS Storage client. If not set we use StorageOptions.getDefaultInstance().
     *
     * @param storage the GCS Storage client
     * @return the builder
     */
    public GCSConfigSourceBuilder setStorage(Storage storage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the GCS Object Name.
     *
     * @return the GCS Object Name
     */
    public String getObjectName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the GCS Object name.
     *
     * @param objectName the GCS Object name
     * @return the builder
     */
    public GCSConfigSourceBuilder setObjectName(String objectName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the GCS Bucket Name.
     *
     * @return the GCS Bucket Name
     */
    public String getBucketName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the GCS Bucket name.
     *
     * @param bucketName the GCS Bucket name
     * @return the builder
     */
    public GCSConfigSourceBuilder setBucketName(String bucketName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
