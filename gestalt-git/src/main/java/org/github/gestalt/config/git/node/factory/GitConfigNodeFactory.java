package org.github.gestalt.config.git.node.factory;

import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.SshSessionFactory;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.git.GitConfigSourceBuilder;
import org.github.gestalt.config.git.config.GitModuleConfig;
import org.github.gestalt.config.loader.ConfigLoaderService;
import org.github.gestalt.config.loader.ConfigLoaderUtils;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.factory.ConfigNodeFactory;
import org.github.gestalt.config.node.factory.ConfigNodeFactoryConfig;
import org.github.gestalt.config.utils.GResultOf;
import java.nio.file.Path;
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
public class GitConfigNodeFactory implements ConfigNodeFactory {

    public static final String SOURCE_TYPE = "git";

    public static final String PARAMETER_BUCKET_REPO_URI = "repoURI";

    public static final String PARAMETER_OBJECT_BRANCH = "branch";

    public static final String PARAMETER_CONFIG_FILE_PATH = "configFilePath";

    public static final String PARAMETER_LOCAL_REPO_PATH = "localRepoDirectory";

    private static final System.Logger logger = System.getLogger(GitConfigNodeFactory.class.getName());

    private ConfigLoaderService configLoaderService;

    private CredentialsProvider credentials;

    private SshSessionFactory sshSessionFactory;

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
