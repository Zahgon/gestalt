package org.github.gestalt.config.node.factory;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.loader.ConfigLoaderService;
import org.github.gestalt.config.loader.ConfigLoaderUtils;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.source.ClassPathConfigSourceBuilder;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Factory for creating a Classpath Config Node from parameters.
 *
 * <p>Load a config source from a classpath then converts it to a config node
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class ClassPathConfigNodeFactory implements ConfigNodeFactory {

    public static final String SOURCE_TYPE = "classPath";

    public static final String PARAMETER_RESOURCE = "resource";

    private ConfigLoaderService configLoaderService;

    @Override
    public void applyConfig(ConfigNodeFactoryConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean supportsType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<List<ConfigNode>> build(Map<String, String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
