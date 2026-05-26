package org.github.gestalt.config.utils;

import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility to build an error message from a list of validations.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ErrorsUtil {

    private ErrorsUtil() {
    }

    /**
     * Create an error message from a message and the list of errors.
     *
     * @param message to prepend the error
     * @param errors  list of validation errors.
     * @return string of the error
     */
    public static String buildErrorMessage(String message, List<ValidationError> errors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * build an error message from a list of validations.
     *
     * @param errors list of validation errors.
     * @return string of the error
     */
    public static String buildErrorMessage(List<ValidationError> errors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if a result has errors that we should fail on.
     *
     * @param results       results to check for an error.
     * @param gestaltConfig configuration on which errors should fail.
     * @param <T>           type of the result.
     * @return if we should fails on the results.
     */
    public static <T> boolean checkErrorsShouldFail(GResultOf<T> results, GestaltConfig gestaltConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If we should ignore a specific error.
     *
     * @param error         the error to check if we should ignore.
     * @param gestaltConfig configuration on which errors should fail.
     * @return if we should fail on this error.
     */
    public static boolean ignoreError(ValidationError error, GestaltConfig gestaltConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
