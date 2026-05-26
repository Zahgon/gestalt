package org.github.gestalt.config.source;

import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.Pair;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Load a config source from a URL. A format for the data in the string must also be provided.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class URLConfigSource implements ConfigSource {

    private final String sourceURL;

    private final URL source;

    private final UUID id = UUID.randomUUID();

    private final Tags tags;

    /**
     * Create a URLConfigSource to load a config from a URL.
     *
     * @param sourceURL source URL
     * @throws GestaltException any exceptions
     */
    public URLConfigSource(String sourceURL) throws GestaltException {
        this(sourceURL, Tags.of());
    }

    /**
     * Create a URLConfigSource to load a config from a URL.
     *
     * @param sourceURL source URL
     * @param tags      tags associated with the source
     * @throws GestaltException any exceptions
     * @deprecated Tags should be added via the builder. Storage of the tags have been moved to {@link ConfigSourcePackage#getTags()}.
     */
    @Deprecated(since = "0.26.0", forRemoval = true)
    public URLConfigSource(String sourceURL, Tags tags) throws GestaltException {
        this.sourceURL = sourceURL;
        if (this.sourceURL == null) {
            throw new GestaltException("The url string provided was null");
        }
        try {
            source = URI.create(this.sourceURL).toURL();
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new GestaltException("Exception creating URL " + sourceURL + ", with error: " + e.getMessage(), e);
        }
        this.tags = tags;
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

    @Override
    public List<Pair<String, String>> loadList() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the extension of a file to get the file format at a URL.
     *
     * @param url the name of the file at a url
     * @return the extension of the file
     */
    private String format(String url) {
        int index = url.lastIndexOf('.');
        if (index > 0) {
            return url.substring(index + 1);
        } else {
            return "";
        }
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
