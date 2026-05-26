package org.github.gestalt.config.cdi;

import jakarta.enterprise.inject.Default;
import jakarta.enterprise.inject.spi.Annotated;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.InjectionPoint;
import jakarta.enterprise.util.AnnotationLiteral;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Set;

class MetadataInjectionPoint implements InjectionPoint {

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Annotation> getQualifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Bean<?> getBean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Member getMember() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Annotated getAnnotated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTransient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
