package org.github.gestalt.config.cdi;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.context.spi.CreationalContext;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.InjectionPoint;
import jakarta.enterprise.util.AnnotationLiteral;
import org.github.gestalt.config.Gestalt;
import org.github.gestalt.config.exceptions.GestaltException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Set;

/**
 * Based on <a href="https://github.com/smallrye/smallrye-config/tree/3.1.1/cdi">...</a>.
 */
public final class GestaltConfigsInjectionBean<T> implements Bean<T> {

    private final ConfigClassWithPrefix configClassWithPrefix;

    private final Set<Annotation> qualifiers;

    GestaltConfigsInjectionBean(final ConfigClassWithPrefix configClassWithPrefix) {
        this.configClassWithPrefix = configClassWithPrefix;
        this.qualifiers = Collections.singleton(InjectConfigs.Literal.of(configClassWithPrefix.getPrefix()));
    }

    @Override
    @SuppressWarnings({ "unchecked" })
    public Class<T> getBeanClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<InjectionPoint> getInjectionPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T create(final CreationalContext<T> creationalContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy(final T instance, final CreationalContext<T> creationalContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Type> getTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Annotation> getQualifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Annotation> getScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Class<? extends Annotation>> getStereotypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAlternative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("UnusedNestedClass")
    private static final class InjectConfigsLiteral extends AnnotationLiteral<InjectConfigs> implements InjectConfigs {

        @Override
        public String prefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
