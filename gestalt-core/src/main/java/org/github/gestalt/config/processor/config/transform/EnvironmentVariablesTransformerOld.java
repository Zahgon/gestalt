package org.github.gestalt.config.processor.config.transform;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.SystemWrapper;

/**
 * Allows you to inject Environment Variables into leaf values that match ${envVar:key},
 * where the key is used to lookup into the Environment Variables.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 * @deprecated use {@link EnvironmentVariablesTransformer}
 */
@ConfigPriority(100)
@Deprecated(since = "0.20.1", forRemoval = true)
public final class EnvironmentVariablesTransformerOld implements Transformer {

    private static final System.Logger logger = System.getLogger(EnvironmentVariablesTransformerOld.class.getName());

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<String> process(String path, String key, String rawValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
