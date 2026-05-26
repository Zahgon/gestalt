package org.github.gestalt.config.azure.errors;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;

/**
 * Validation errors for Azure Module.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class AzureValidationErrors {

    private AzureValidationErrors() {
    }

    public static class AzureModuleConfigNotSet extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        public AzureModuleConfigNotSet(String path, String rawSubstitution) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.rawSubstitution = rawSubstitution;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ExceptionProcessingAzureSecret extends ValidationError {

        private final String path;

        private final String secret;

        private final String transformer;

        private final Exception ex;

        public ExceptionProcessingAzureSecret(String path, String secret, String transformer, Exception ex) {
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
