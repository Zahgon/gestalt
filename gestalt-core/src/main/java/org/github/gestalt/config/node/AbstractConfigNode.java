package org.github.gestalt.config.node;

import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import java.util.*;

public abstract class AbstractConfigNode implements ConfigNode {

    protected final Map<String, List<MetaDataValue<?>>> metadata;

    public AbstractConfigNode(Map<String, List<MetaDataValue<?>>> metadata) {
        this.metadata = Map.copyOf(Objects.requireNonNullElse(metadata, Collections.emptyMap()));
    }

    @Override
    public abstract NodeType getNodeType();

    @Override
    public Optional<String> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigNode> getIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigNode> getKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<MetaDataValue<?>> getMetadata(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<MetaDataValue<?>>> getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasMetadata(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public abstract String printer(String path, SecretConcealer secretConcealer, SentenceLexer lexer);
}
