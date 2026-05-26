package org.github.gestalt.config.processor.config.transform;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.utils.GResultOf;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Allows you to load the contents of a file into a string substitution.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class FileTransformer implements Transformer {

    // NOPMD
    private final int prefixLength = (name() + ":").length();

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<String> process(String path, String key, String rawValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
