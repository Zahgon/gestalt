package org.github.gestalt.config.source;

import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.Pair;
import org.github.gestalt.config.utils.StringUtils;
import org.github.gestalt.config.utils.SystemWrapper;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Convert the Environment Variables to a property file.
 * Apply the supplied transforms as we convert it.
 * Then write that as an input stream for the next stage in the parsing.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class EnvironmentConfigSource implements ConfigSource {

    /**
     * Format for the EnvironmentConfigSource.
     */
    public static final String ENV_VARS = "envVars";

    private final UUID id = UUID.randomUUID();

    private final boolean failOnErrors;

    private final String prefix;

    private final boolean ignoreCaseOnPrefix;

    private final boolean removePrefix;

    private final Tags tags;

    private final Pattern startsWith = Pattern.compile("^[^a-zA-Z0-9]");

    /**
     * Default constructor for EnvironmentConfigSource.
     * By default, it will not fail on errors  while loading Env Vars since they
     * are often uncontrolled and may not follow expected conventions of this library.
     */
    public EnvironmentConfigSource() {
        this("", false, false, false, Tags.of());
    }

    /**
     * constructor for EnvironmentConfigSource.
     *
     * @param failOnErrors Do not fail on errors while loading Env Vars since they
     *                     are often uncontrolled and may not follow expected conventions of this library.
     */
    public EnvironmentConfigSource(boolean failOnErrors) {
        this("", false, false, failOnErrors, Tags.of());
    }

    /**
     * Specify if you want to only parse the Environment variables that have a prefix.
     * By default, it will remove the prefix from the output and ignores the case on matching the prefix.
     *
     * @param prefix       only use the Environment variables that have a prefix.
     * @param removePrefix if we should remove the prefix
     */
    public EnvironmentConfigSource(String prefix, boolean removePrefix) {
        this(prefix, false, removePrefix, false, Tags.of());
    }

    /**
     * Specify if you want to only parse the Environment variables that have a prefix.
     * By default, it will remove the prefix from the output and ignores the case on matching the prefix.
     *
     * @param prefix             only use the Environment variables that have a prefix.
     * @param ignoreCaseOnPrefix Ignore the case on matching the prefix
     * @param removePrefix       if we should remove the prefix
     */
    public EnvironmentConfigSource(String prefix, boolean ignoreCaseOnPrefix, boolean removePrefix) {
        this(prefix, ignoreCaseOnPrefix, removePrefix, false, Tags.of());
    }

    /**
     * Specify if you want to only parse the Environment variables that have a prefix.
     * By default it will remove the prefix from the output, and it will only match the exact case.
     *
     * @param prefix only use the Environment variables that have a prefix.
     */
    public EnvironmentConfigSource(String prefix) {
        this(prefix, false, true, false, Tags.of());
    }

    /**
     * Specify if you want to only parse the Environment variables that have a prefix.
     *
     * @param prefix             only use the Environment variables that have a prefix.
     * @param ignoreCaseOnPrefix Ignore the case on matching the prefix
     * @param removePrefix       If you should remove the prefix from the output
     * @param failOnErrors       Do not fail on errors while loading Env Vars since they
     *                           are often uncontrolled and may not follow expected conventions of this library.
     */
    public EnvironmentConfigSource(String prefix, boolean ignoreCaseOnPrefix, boolean removePrefix, boolean failOnErrors) {
        this.failOnErrors = failOnErrors;
        this.prefix = prefix;
        this.ignoreCaseOnPrefix = ignoreCaseOnPrefix;
        this.removePrefix = removePrefix;
        this.tags = Tags.of();
    }

    /**
     * Specify if you want to only parse the Environment variables that have a prefix.
     *
     * @param prefix             only use the Environment variables that have a prefix.
     * @param ignoreCaseOnPrefix Ignore the case on matching the prefix
     * @param removePrefix       If you should remove the prefix from the output
     * @param failOnErrors       Do not fail on errors while loading Env Vars since they
     *                           are often uncontrolled and may not follow expected conventions of this library.
     * @param tags               set of tags associated with this source.
     * @deprecated Tags should be added via the builder. Storage of the tags have been moved to {@link ConfigSourcePackage#getTags()}.
     */
    @Deprecated(since = "0.26.0", forRemoval = true)
    public EnvironmentConfigSource(String prefix, boolean ignoreCaseOnPrefix, boolean removePrefix, boolean failOnErrors, Tags tags) {
        this.failOnErrors = failOnErrors;
        this.prefix = prefix;
        this.ignoreCaseOnPrefix = ignoreCaseOnPrefix;
        this.removePrefix = removePrefix;
        this.tags = tags;
    }

    @Override
    public boolean failOnErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream loadStream() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * gets the Environment Variables and converts them to a list of pairs. The first is the key and the second the value.
     *
     * @return list of environment variables.
     */
    @Override
    public List<Pair<String, String>> loadList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UUID id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tags getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
