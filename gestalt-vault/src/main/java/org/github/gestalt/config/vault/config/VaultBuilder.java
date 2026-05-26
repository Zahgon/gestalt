package org.github.gestalt.config.vault.config;

import io.github.jopenlibs.vault.Vault;
import org.github.gestalt.config.exceptions.GestaltConfigurationException;
import io.github.jopenlibs.vault.VaultConfig;

/**
 * Builder for creating Vault specific configuration.
 * You can either provide the VaultConfig and the builder will create the client,
 * or you can provide a Vault client yourself.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class VaultBuilder {

    private VaultConfig vaultConfig;

    private Vault vault;

    private VaultBuilder() {
    }

    /**
     * Create a builder to create the Vault config.
     *
     * @return a builder to create the Vault config.
     */
    public static VaultBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VaultConfig getVaultConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VaultBuilder setVaultConfig(VaultConfig vaultConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vault getVault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VaultBuilder setVault(Vault vault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VaultModuleConfig build() throws GestaltConfigurationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
