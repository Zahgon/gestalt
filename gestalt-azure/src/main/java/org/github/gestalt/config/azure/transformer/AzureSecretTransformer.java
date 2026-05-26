package org.github.gestalt.config.azure.transformer;

import com.azure.identity.DefaultAzureCredentialBuilder;
import com.azure.security.keyvault.secrets.SecretClient;
import com.azure.security.keyvault.secrets.SecretClientBuilder;
import com.azure.security.keyvault.secrets.models.KeyVaultSecret;
import org.github.gestalt.config.azure.config.AzureModuleConfig;
import org.github.gestalt.config.azure.errors.AzureValidationErrors;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorConfig;
import org.github.gestalt.config.processor.config.transform.Transformer;
import org.github.gestalt.config.utils.GResultOf;

/**
 * Allows you to substitute an Azure secret using ${azureSecret:secretName}.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class AzureSecretTransformer implements Transformer {

    private static final System.Logger logger = System.getLogger(AzureSecretTransformer.class.getName());

    private SecretClient secretClient;

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyConfig(ConfigNodeProcessorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<String> process(String path, String secretNameKey, String rawValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
