package org.github.gestalt.config.google.builder;

import com.google.cloud.storage.Storage;
import org.github.gestalt.config.google.config.GoogleModuleConfig;

/**
 * Builder for creating Google specific configuration.
 * You can either specify the project ID or it will get it from the default.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class GoogleModuleConfigBuilder {

    private String projectId;

    private Storage storage;

    private GoogleModuleConfigBuilder() {
    }

    /**
     * Create a builder to create the Google config.
     *
     * @return a builder to create the Google config.
     */
    public static GoogleModuleConfigBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * project Id to use for Google.
     *
     * @return project Id to use for Google
     */
    public String getProjectId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set project Id to use for Google.
     *
     * @param projectId region to use for aws
     * @return the builder
     */
    public GoogleModuleConfigBuilder setProjectId(String projectId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the storage client.
     *
     * @return the storage client.
     */
    public Storage getStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the storage client.
     *
     * @param storage the storage client
     * @return the builder
     */
    public GoogleModuleConfigBuilder setStorage(Storage storage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GoogleModuleConfig build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
