package org.github.gestalt.config.source;

import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;

/**
 * ConfigSourceBuilder for the String Config Source.
 *
 * <p>Load a config source from a String. The string must be in the format provided, so if a property file it would be
 * db.port = 1234
 * db.password = password
 * dp.user = notroot
 *
 * <p>If the format is json the string would be
 * {
 * db {
 * "port" = 1234
 * "password" = "password"
 * "user" = "notroot"
 * }.
 * }
 *
 * <p>A format for the data in the string must also be provided.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class StringConfigSourceBuilder extends SourceBuilder<StringConfigSourceBuilder, StringConfigSource> {

    private String config;

    private String format;

    /**
     * private constructor, use the builder method.
     */
    private StringConfigSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static StringConfigSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the string based config source.
     *
     * @return the string based config source
     */
    public String getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the string based config source.
     *
     * @param config the string based config source.
     * @return the builder
     */
    public StringConfigSourceBuilder setConfig(String config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the format the String Based Config source represents.
     *
     * @return the format the String Based Config source represents.
     */
    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the format the String Based Config source represents.
     *
     * @param format the format the String Based Config source represents.
     * @return the builder
     */
    public StringConfigSourceBuilder setFormat(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
