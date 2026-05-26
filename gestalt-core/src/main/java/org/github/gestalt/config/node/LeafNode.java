package org.github.gestalt.config.node;

import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import java.util.*;

/**
 * leaf node that holds a value.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class LeafNode extends AbstractConfigNode {

    private final String value;

    /**
     * Construct a leaf node that holds a single value.
     *
     * @param value string value for current leaf node
     */
    public LeafNode(String value) {
        this(value, Map.of());
    }

    /**
     * Constructs a lead node that holds a single value as well as some metadata.
     *
     * @param value    string value for current leaf node
     * @param metadata metadata associated with the node.
     */
    public LeafNode(String value, Map<String, List<MetaDataValue<?>>> metadata) {
        super(metadata);
        this.value = value;
    }

    /**
     * Returns a duplicate of the current leaf with a new value.
     *
     * @param value new value for leaf
     * @return duplicated leaf node
     */
    public LeafNode duplicate(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getValueInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeType getNodeType() {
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
