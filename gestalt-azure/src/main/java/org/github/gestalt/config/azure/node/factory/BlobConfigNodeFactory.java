package org.github.gestalt.config.azure.node.factory;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.common.StorageSharedKeyCredential;
import org.github.gestalt.config.azure.blob.BlobConfigSourceBuilder;
import org.github.gestalt.config.azure.config.AzureModuleConfig;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.loader.ConfigLoaderService;
import org.github.gestalt.config.loader.ConfigLoaderUtils;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.factory.ConfigNodeFactory;
import org.github.gestalt.config.node.factory.ConfigNodeFactoryConfig;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Factory for creating an Azure Blob Config Node from parameters.
 *
 * <p>Load a config source from a File then converts it to a config node
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class BlobConfigNodeFactory implements ConfigNodeFactory {

    public static final String SOURCE_TYPE = "blob";

    public static final String PARAMETER_ENDPOINT = "endpoint";

    public static final String PARAMETER_CONTAINER = "container";

    public static final String PARAMETER_BLOB = "blob";

    private static final System.Logger logger = System.getLogger(BlobConfigNodeFactory.class.getName());

    private ConfigLoaderService configLoaderService;

    private BlobClient blobClient;

    private StorageSharedKeyCredential credential;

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
