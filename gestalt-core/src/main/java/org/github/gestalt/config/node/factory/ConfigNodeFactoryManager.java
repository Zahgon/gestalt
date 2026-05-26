package org.github.gestalt.config.node.factory;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service that takes in the Config Source Parameters, extracts the source type, finds the factory for the source and builds it.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class ConfigNodeFactoryManager implements ConfigNodeFactoryService {

    public static final String SOURCE = "source";

    private final List<ConfigNodeFactory> configSourceFactories;

    public ConfigNodeFactoryManager(List<ConfigNodeFactory> configSourceFactories) {
        this.configSourceFactories = new ArrayList<>(configSourceFactories);
    }

    @Override
    public void addConfigSourceFactories(List<ConfigNodeFactory> configSourceFactories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<List<ConfigNode>> build(Map<String, String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
