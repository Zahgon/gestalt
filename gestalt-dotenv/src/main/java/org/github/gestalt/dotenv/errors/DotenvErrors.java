package org.github.gestalt.dotenv.errors;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;

/**
 * Errors for Dotenv Module.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2026.
 */
final public class DotenvErrors {

    private DotenvErrors() {
        // private constructor for utility class
    }

    /**
     * While trying to get a configuration, was unable to find a value.
     */
    public static class NoDotenvPropertyFoundPostProcess extends ValidationError {

        private final String path;

        private final String property;

        public NoDotenvPropertyFoundPostProcess(String path, String property) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.property = property;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DotenvNotConfiguredPostProcess extends ValidationError {

        private final String path;

        private final String property;

        public DotenvNotConfiguredPostProcess(String path, String property) {
            super(ValidationLevel.ERROR);
            this.path = path;
            this.property = property;
        }

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
