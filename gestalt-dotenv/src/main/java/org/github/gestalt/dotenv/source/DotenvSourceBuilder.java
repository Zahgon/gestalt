package org.github.gestalt.dotenv.source;

import io.github.cdimascio.dotenv.Dotenv;
import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.source.ConfigSourcePackage;
import org.github.gestalt.config.source.EnvironmentConfigSource;
import org.github.gestalt.config.source.MapConfigSource;
import java.util.Objects;

/**
 * ConfigSourceBuilder for the Dotenv Config Source.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2026.
 */
public final class DotenvSourceBuilder extends SourceBuilder<DotenvSourceBuilder, MapConfigSource> {

    private Dotenv dotenv;

    private Dotenv.Filter filter;

    private String format = EnvironmentConfigSource.ENV_VARS;

    /**
     * private constructor, use the builder method.
     */
    private DotenvSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static DotenvSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the Dotenv that backs the config source.
     *
     * @param dotenv the Dotenv that backs the config source.
     * @return the builder
     */
    public DotenvSourceBuilder setDotenv(Dotenv dotenv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the filter to filter which entries to load.
     *
     * @param filter the filter
     * @return the builder
     */
    public DotenvSourceBuilder setFilter(Dotenv.Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the format of the config source, defaults to load like environment variables.
     *
     * @param format the format
     * @return the builder
     */
    public DotenvSourceBuilder setFormat(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
