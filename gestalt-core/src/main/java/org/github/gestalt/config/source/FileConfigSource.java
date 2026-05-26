package org.github.gestalt.config.source;

import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.Pair;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Load a config source from a local file.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class FileConfigSource implements ConfigSource {

    private static final System.Logger logger = System.getLogger(FileConfigSource.class.getName());

    private final Path path;

    private final UUID id = UUID.randomUUID();

    private final Tags tags;

    /**
     * Constructor for a File Config Source.
     *
     * @param file where to load the File with the configuration
     * @throws GestaltException any exceptions.
     */
    public FileConfigSource(File file) throws GestaltException {
        this(Objects.requireNonNull(file, "file can not be null").toPath(), Tags.of());
    }

    /**
     * Constructor for a File Config Source.
     *
     * @param file where to load the File with the configuration
     * @param tags tags associated with the source
     * @throws GestaltException any exceptions.
     * @deprecated Tags should be added via the builder. Storage of the tags have been moved to {@link ConfigSourcePackage#getTags()}.
     */
    @Deprecated(since = "0.26.0", forRemoval = true)
    public FileConfigSource(File file, Tags tags) throws GestaltException {
        this(Objects.requireNonNull(file, "file can not be null").toPath(), tags);
    }

    /**
     * Constructor for a File Config Source.
     *
     * @param path where to load the File with the configuration
     * @throws GestaltException any exceptions.
     */
    public FileConfigSource(Path path) throws GestaltException {
        this(path, Tags.of());
    }

    /**
     * Constructor for a File Config Source.
     *
     * @param path where to load the File with the configuration
     * @param tags tags associated with the source
     * @throws GestaltException any exceptions.
     */
    public FileConfigSource(Path path, Tags tags) throws GestaltException {
        this.path = validatePath(path);
        this.tags = tags;
    }

    private Path validatePath(Path path) throws GestaltException {
        Objects.requireNonNull(path, "Path can not be null");
        if (!Files.exists(path)) {
            throw new GestaltException("File does not exist from path: " + path);
        } else if (!Files.isRegularFile(path)) {
            throw new GestaltException("Path is not a regular file: " + path);
        } else if (!Files.isReadable(path)) {
            throw new GestaltException("Path is not a readable: " + path);
        } else if (format(path).isEmpty()) {
            logger.log(System.Logger.Level.DEBUG, "Unable to find a format for the file: {0}", path);
        }
        return path;
    }

    /**
     * The path to the file.
     *
     * @return path to the file
     */
    public Path getPath() {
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

    @Override
    public List<Pair<String, String>> loadList() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the extension of a file to get the file format.
     *
     * @param path the name of the file
     * @return the extension of the file
     */
    private String format(Path path) {
        String fileName = path.getFileName().toString();
        int index = fileName.lastIndexOf('.');
        if (index > 0) {
            return fileName.substring(index + 1);
        } else {
            return "";
        }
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
