package org.github.gestalt.config.node;

import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import org.github.gestalt.config.utils.PathUtil;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Map node holds a map of config nodes we can get by key.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class MapNode extends AbstractConfigNode {

    private final Map<String, ConfigNode> nodes;

    /**
     * Construct the MapNode by providing a map for the current tree.
     *
     * @param mapNode map for the current tree
     */
    public MapNode(Map<String, ConfigNode> mapNode) {
        this(mapNode, Map.of());
    }

    public MapNode(Map<String, ConfigNode> mapNode, Map<String, List<MetaDataValue<?>>> metadata) {
        super(metadata);
        this.nodes = Collections.unmodifiableMap(Objects.requireNonNullElse(mapNode, Collections.emptyMap()));
    }

    @Override
    public NodeType getNodeType() {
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
    public Map<String, List<MetaDataValue<?>>> getRolledUpMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the map node.
     *
     * @return Get the map node
     */
    public Map<String, ConfigNode> getMapNode() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String printer(String path, SecretConcealer secretConcealer, SentenceLexer lexer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
