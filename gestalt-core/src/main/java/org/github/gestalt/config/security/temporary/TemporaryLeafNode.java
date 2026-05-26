package org.github.gestalt.config.security.temporary;

import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.node.NodeType;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Temporary leaf node that holds a decorated leaf node.
 * Once the leaf value has been read the accessCount times, it will release the decorated node by setting it to null.
 * Eventually the decorated node should be garbage collected. but while waiting for GC it may still be found in memory.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class TemporaryLeafNode extends LeafNode {

    private final AtomicInteger accessCount;

    private LeafNode decoratedNode;

    public TemporaryLeafNode(LeafNode decoratedNode, int accessCount, Map<String, List<MetaDataValue<?>>> metadata) {
        super("", metadata);
        this.accessCount = new AtomicInteger(accessCount);
        this.decoratedNode = decoratedNode;
    }

    @Override
    public LeafNode duplicate(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeType getNodeType() {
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
