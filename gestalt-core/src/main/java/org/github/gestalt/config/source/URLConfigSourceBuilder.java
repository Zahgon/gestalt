package org.github.gestalt.config.source;

import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;

/**
 * ConfigSourceBuilder for the URL Config Source.
 *
 * <p>Create a URLConfigSource to load a config from a URL.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class URLConfigSourceBuilder extends SourceBuilder<URLConfigSourceBuilder, URLConfigSource> {

    private String sourceURL;

    /**
     * private constructor, use the builder method.
     */
    private URLConfigSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static URLConfigSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the URL to find the config source at.
     *
     * @return the URL to find the config source at.
     */
    public String getSourceURL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the URL to find the config source at.
     *
     * @param sourceURL the URL to find the config source at.
     * @return the builder
     */
    public URLConfigSourceBuilder setSourceURL(String sourceURL) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
