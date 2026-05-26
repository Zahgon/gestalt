package org.github.gestalt.config.processor.result.validation;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.observations.ObservationService;
import org.github.gestalt.config.processor.result.ResultProcessor;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.ClassUtils;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.stream.Collectors;

@ConfigPriority(300)
public class ValidationResultProcessor implements ResultProcessor {

    private GestaltConfig gestaltConfig;

    private ObservationService observationService;

    private final List<ConfigValidator> configValidators;

    public ValidationResultProcessor() {
        configValidators = new ArrayList<>();
        ServiceLoader<ConfigValidator> loader = ServiceLoader.load(ConfigValidator.class);
        loader.forEach(configValidators::add);
    }

    public ValidationResultProcessor(List<ConfigValidator> configValidators, ObservationService observationService) {
        this.configValidators = configValidators;
        this.observationService = observationService;
    }

    @Override
    public void applyConfig(GestaltConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> GResultOf<T> processResults(GResultOf<T> results, String path, boolean isOptional, T defaultVal, TypeCapture<T> klass, Tags tags) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> boolean shouldValidate(TypeCapture<T> klass) {
        return !klass.isAssignableFrom(String.class) && !ClassUtils.isPrimitiveOrWrapper(klass.getRawType());
    }

    private void updateValidationObservations(List<ValidationError> errors) {
        if (gestaltConfig != null && gestaltConfig.isObservationsEnabled() && observationService != null) {
            observationService.recordObservation("get.config.validation.error", errors.size(), Tags.of());
        }
    }
}
