package org.github.gestalt.config.node;

import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import org.github.gestalt.config.utils.PathUtil;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Array config node that holds a list of configs.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ArrayNode extends AbstractConfigNode {

    private final List<ConfigNode> values;

    /**
     * Construct an Array node by providing a list of nodes.
     *
     * @param values list of nodes
     */
    public ArrayNode(List<ConfigNode> values) {
        this(values, Map.of());
    }

    public ArrayNode(List<ConfigNode> values, Map<String, List<MetaDataValue<?>>> metadata) {
        super(metadata);
        this.values = Collections.unmodifiableList(Objects.requireNonNullElse(values, Collections.emptyList()));
    }

    @Override
    public NodeType getNodeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigNode> getIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get the underlying array for the node.
     *
     * @return the underlying array
     */
    public List<ConfigNode> getArray() {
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
