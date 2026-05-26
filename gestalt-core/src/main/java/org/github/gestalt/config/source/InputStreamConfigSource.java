package org.github.gestalt.config.source;

import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.Pair;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Load a config source from an Input Stream.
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
public final class InputStreamConfigSource implements ConfigSource {

    private final InputStream config;

    private final String format;

    private final UUID id = UUID.randomUUID();

    /**
     * Create a Configuration from a provided string. Must alos provide the format.
     *
     * @param config config as a string.
     * @param format format for the string.
     * @throws GestaltException any exception
     */
    public InputStreamConfigSource(InputStream config, String format) throws GestaltException {
        this.config = config;
        if (config == null) {
            throw new GestaltException("The InputStream provided was null");
        }
        this.format = format;
        if (format == null) {
            throw new GestaltException("The InputStream format provided was null");
        }
    }

    @Override
    public boolean hasStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream loadStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Pair<String, String>> loadList() throws GestaltException {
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
