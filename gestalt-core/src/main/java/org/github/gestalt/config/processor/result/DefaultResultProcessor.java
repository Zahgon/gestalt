package org.github.gestalt.config.processor.result;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.GResultOf;

@ConfigPriority(600)
public class DefaultResultProcessor implements ResultProcessor {

    @Override
    public <T> GResultOf<T> processResults(GResultOf<T> results, String path, boolean isOptional, T defaultVal, TypeCapture<T> klass, Tags tags) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
