package org.github.gestalt.config.aws.errors;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;
import java.util.Arrays;

/**
 * Validation errors for AWS Module.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class AWSValidationErrors {

    private AWSValidationErrors() {
    }

    public static class AWSModuleConfigNotSet extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        public AWSModuleConfigNotSet(String path, String rawSubstitution) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.rawSubstitution = rawSubstitution;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class AWSSecretInvalid extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        private final String[] parts;

        public AWSSecretInvalid(String path, String rawSubstitution, String[] parts) {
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

    public static class AWSSecretDoesNotExist extends ValidationError {

        private final String path;

        private final String secretName;

        private final String secretKey;

        private final String rawValue;

        public AWSSecretDoesNotExist(String path, String secretName, String secretKey, String rawValue) {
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

    public static class ExceptionProcessingAWSSecret extends ValidationError {

        private final String path;

        private final String secret;

        private final String transformer;

        private final Exception ex;

        public ExceptionProcessingAWSSecret(String path, String secret, String transformer, Exception ex) {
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

    public static class AWSS3ClientConfigNotSet extends ValidationError {

        private final String path;

        private final String rawSubstitution;

        public AWSS3ClientConfigNotSet(String path, String rawSubstitution) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.rawSubstitution = rawSubstitution;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
