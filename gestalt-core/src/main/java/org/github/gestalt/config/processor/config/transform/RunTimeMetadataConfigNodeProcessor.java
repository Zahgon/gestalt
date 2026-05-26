package org.github.gestalt.config.processor.config.transform;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.metadata.IsNoCacheMetadata;
import org.github.gestalt.config.metadata.IsRunTimeStringSubstitutionMetadata;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.processor.config.ConfigNodeProcessor;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorConfig;
import org.github.gestalt.config.utils.GResultOf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Processor that scans nodes to find any run time tokens and marks those nodes with IsRunTimeStringSubstitutionMetadata.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
@ConfigPriority(100)
public final class RunTimeMetadataConfigNodeProcessor implements ConfigNodeProcessor {

    private String openingToken = "#{";

    private String closingToken = "}";

    public RunTimeMetadataConfigNodeProcessor() {
    }

    @Override
    public void applyConfig(ConfigNodeProcessorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> process(String path, ConfigNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
