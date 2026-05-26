package org.github.gestalt.config.security.temporary;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.metadata.IsTemporaryMetadata;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.processor.config.ConfigNodeProcessor;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorConfig;
import org.github.gestalt.config.secret.rules.SecretChecker;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Checks if the node is a leaf and a temporary secret. if it is, replaces the leaf node with a TemporaryLeafNode that can only be accessed
 * a limited number of times. After the limited number of times, the value is released to be GC'ed.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
@ConfigPriority(500)
public class TemporarySecretConfigNodeProcessor implements ConfigNodeProcessor {

    private static final System.Logger logger = System.getLogger(TemporarySecretConfigNodeProcessor.class.getName());

    private final List<Pair<SecretChecker, Integer>> secretCounts = new ArrayList<>();

    @Override
    public void applyConfig(ConfigNodeProcessorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> process(String path, ConfigNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
