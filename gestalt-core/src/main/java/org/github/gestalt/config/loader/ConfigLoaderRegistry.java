package org.github.gestalt.config.loader;

import org.github.gestalt.config.exceptions.GestaltConfigurationException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import static java.lang.System.Logger.Level.WARNING;

/**
 * ConfigLoaderRegistry.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ConfigLoaderRegistry implements ConfigLoaderService {

    private static final System.Logger logger = System.getLogger(ConfigLoaderRegistry.class.getName());

    private List<ConfigLoader> configLoaders = new ArrayList<>();

    @Override
    public void addLoaders(List<ConfigLoader> configLoaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addLoader(ConfigLoader configLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLoaders(List<ConfigLoader> configLoaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ConfigLoader> getConfigLoaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigLoader getLoader(String format) throws GestaltConfigurationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
