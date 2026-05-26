package org.github.gestalt.config.source;

import org.github.gestalt.config.builder.SourceBuilder;
import org.github.gestalt.config.exceptions.GestaltException;
import java.io.File;
import java.nio.file.Path;
import java.util.Objects;

/**
 * ConfigSourceBuilder for the File Config Source.
 *
 * <p>Load a config source from a local file.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class FileConfigSourceBuilder extends SourceBuilder<FileConfigSourceBuilder, FileConfigSource> {

    private Path path;

    /**
     * private constructor, use the builder method.
     */
    private FileConfigSourceBuilder() {
    }

    /**
     * Static function to create the builder.
     *
     * @return the builder
     */
    public static FileConfigSourceBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the path for the config source.
     *
     * @return the path for the config source
     */
    public Path getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the path for the config source.
     *
     * @param path the path for the config source
     * @return the builder
     */
    public FileConfigSourceBuilder setPath(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the file for the config source.
     *
     * @return the file for the config source.
     */
    public File getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the file for the config source.
     *
     * @param file Set the file for the config source.
     * @return the builder
     */
    public FileConfigSourceBuilder setFile(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigSourcePackage build() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
