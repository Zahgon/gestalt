package org.github.gestalt.config.node.factory;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.loader.ConfigLoaderService;
import org.github.gestalt.config.loader.ConfigLoaderUtils;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.source.KubernetesSecretConfigSourceBuilder;
import org.github.gestalt.config.utils.GResultOf;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Factory for creating a Kubernetes Secret Config Node from parameters.
 *
 * <p>Load a config source from a Kubernetes Secret then converts it to a config node
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class KubernetesSecretConfigNodeFactory implements ConfigNodeFactory {

    public static final String SOURCE_TYPE = "k8Secret";

    public static final String PARAMETER_PATH = "path";

    public static final String PARAMETER_FILE = "file";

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
