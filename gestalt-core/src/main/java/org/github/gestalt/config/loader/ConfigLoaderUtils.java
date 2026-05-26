package org.github.gestalt.config.loader;

import org.github.gestalt.config.entity.ConfigNodeContainer;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.source.ConfigSource;
import org.github.gestalt.config.source.ConfigSourcePackage;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.List;

public final class ConfigLoaderUtils {

    private ConfigLoaderUtils() {
    }

    public static GResultOf<List<ConfigNode>> convertSourceToNodes(ConfigSource source, ConfigLoaderService configLoaderService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
