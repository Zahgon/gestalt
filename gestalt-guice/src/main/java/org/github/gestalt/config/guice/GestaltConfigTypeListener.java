package org.github.gestalt.config.guice;

import com.google.inject.TypeLiteral;
import com.google.inject.spi.TypeEncounter;
import com.google.inject.spi.TypeListener;
import org.github.gestalt.config.Gestalt;
import java.lang.reflect.Field;

/**
 * Configures a type listener for the annotation @InjectConfig.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class GestaltConfigTypeListener implements TypeListener {

    private final Gestalt gestalt;

    GestaltConfigTypeListener(Gestalt gestalt) {
        this.gestalt = gestalt;
    }

    @Override
    public <T> void hear(TypeLiteral<T> typeLiteral, TypeEncounter<T> typeEncounter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
