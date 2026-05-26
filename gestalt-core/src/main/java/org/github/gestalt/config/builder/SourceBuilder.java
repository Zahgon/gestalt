package org.github.gestalt.config.builder;

import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.reload.ConfigReloadStrategy;
import org.github.gestalt.config.source.ConfigSource;
import org.github.gestalt.config.source.ConfigSourcePackage;
import org.github.gestalt.config.tag.Tag;
import org.github.gestalt.config.tag.Tags;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Base class for all source builders.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public abstract class //NOPMD
SourceBuilder<//NOPMD
SELF extends SourceBuilder<SELF, T>, //NOPMD
T extends ConfigSource> {

    protected final List<ConfigReloadStrategy> configReloadStrategies = new ArrayList<>();

    protected ConfigSource source;

    protected Tags tags = Tags.of();

    /**
     * Get the tags for the builder.
     *
     * @return the tags for the builder
     */
    public Tags getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the tags for the builder.
     *
     * @param tags the tags for the builder.
     * @return the builder
     */
    public SELF setTags(Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a tag to the  builder.
     *
     * @param tag tag to add to the builder
     * @return the builder
     */
    public SELF addTag(Tag tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a tag to the  builder.
     *
     * @param tagsParam tags to add to the builder
     * @return the builder
     */
    public SELF addTags(Tags tagsParam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the list of ConfigReloadStrategyBuilder for the builder.
     *
     * @return list of ConfigReloadStrategyBuilder for the builder.
     */
    public List<ConfigReloadStrategy> getConfigReloadStrategies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a ConfigReloadStrategyBuilder to the builder.
     *
     * @param configReloadStrategy ConfigReloadStrategyBuilder to add to the builder
     * @return the builder
     */
    public SELF addConfigReloadStrategy(ConfigReloadStrategy configReloadStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the ConfigSourcePackage with the config source, tags and any reload strategies.
     *
     * @return the ConfigSourcePackage with the config source, tags and any reload strategies.
     * @throws GestaltException exceptions if any of the required properties are not set.
     */
    public abstract ConfigSourcePackage build() throws GestaltException;

    protected ConfigSourcePackage buildPackage(ConfigSource source) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected final SELF self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
