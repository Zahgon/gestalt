package org.github.gestalt.config.micrometer.observations;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.observations.ObservationRecord;
import org.github.gestalt.config.observations.ObservationRecorder;
import org.github.gestalt.config.micrometer.builder.MicrometerModuleConfigBuilder;
import org.github.gestalt.config.micrometer.config.MicrometerModuleConfig;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.GResultOf;
import java.util.stream.Collectors;

/**
 * Micrometer implementation of the ObservationRecorder. Allows you to submit metrics to your meterRegistry.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class MicrometerObservationRecorder implements ObservationRecorder {

    private static final System.Logger logger = System.getLogger(MicrometerObservationRecorder.class.getName());

    private MicrometerModuleConfig micrometerModuleConfig;

    private MeterRegistry meterRegistry;

    @Override
    public String recorderId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MeterRegistry getMeterRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyConfig(GestaltConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> ObservationRecord startGetConfig(String path, TypeCapture<T> klass, Tags tags, boolean isOptional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObservationRecord startObservation(String metric, Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finalizeObservation(ObservationRecord marker, Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void recordObservation(String observation, double count, Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void recordObservation(GResultOf<T> results, String path, TypeCapture<T> klass, Tags tags, boolean isOptional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
