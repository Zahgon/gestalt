package org.github.gestalt.config.vault.errors;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;
import java.util.Arrays;

/**
 * Validation errors for Vault Module.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class VaultValidationErrors {

    private VaultValidationErrors() {
    }

    public static class VaultModuleConfigNotSet extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        public VaultModuleConfigNotSet(String path, String rawSubstitution) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.rawSubstitution = rawSubstitution;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class VaultSecretInvalid extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        private final String[] parts;

        public VaultSecretInvalid(String path, String rawSubstitution, String[] parts) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.rawSubstitution = rawSubstitution;
            this.parts = parts;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class VaultSecretDoesNotExist extends ValidationError {

        private final String path;

        private final String secretName;

        private final String secretKey;

        private final String rawValue;

        public VaultSecretDoesNotExist(String path, String secretName, String secretKey, String rawValue) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.secretName = secretName;
            this.secretKey = secretKey;
            this.rawValue = rawValue;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ExceptionProcessingVaultSecret extends ValidationError {

        private final String path;

        private final String secret;

        private final String transformer;

        private final Exception ex;

        public ExceptionProcessingVaultSecret(String path, String secret, String transformer, Exception ex) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.secret = secret;
            this.transformer = transformer;
            this.ex = ex;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
