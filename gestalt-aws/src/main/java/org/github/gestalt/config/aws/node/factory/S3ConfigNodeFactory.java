package org.github.gestalt.config.aws.node.factory;

import org.github.gestalt.config.aws.config.AWSModuleConfig;
import org.github.gestalt.config.aws.errors.AWSValidationErrors;
import org.github.gestalt.config.aws.s3.S3ConfigSourceBuilder;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.loader.ConfigLoaderService;
import org.github.gestalt.config.loader.ConfigLoaderUtils;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.factory.ConfigNodeFactory;
import org.github.gestalt.config.node.factory.ConfigNodeFactoryConfig;
import org.github.gestalt.config.utils.GResultOf;
import software.amazon.awssdk.services.s3.S3Client;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Factory for creating a S3 Config Node from parameters.
 *
 * <p>Load a config source from a File then converts it to a config node
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class S3ConfigNodeFactory implements ConfigNodeFactory {

    public static final String SOURCE_TYPE = "s3";

    public static final String PARAMETER_BUCKET = "bucket";

    public static final String PARAMETER_KEY = "key";

    private static final System.Logger logger = System.getLogger(S3ConfigNodeFactory.class.getName());

    private ConfigLoaderService configLoaderService;

    private S3Client s3Client;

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
