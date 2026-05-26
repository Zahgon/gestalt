/*
 * Copyright 2017 Red Hat, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.github.gestalt.config.cdi;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.context.spi.CreationalContext;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.spi.*;
import jakarta.enterprise.util.AnnotationLiteral;
import jakarta.inject.Provider;
import org.github.gestalt.config.Gestalt;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.GResultOf;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

/**
 * Based on <a href="https://github.com/smallrye/smallrye-config/tree/3.1.1/cdi">...</a>.
 *
 * @author <a href="mailto:struberg@yahoo.de">Mark Struberg</a>
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class GestaltConfigInjectionBean<T> implements Bean<T>, PassivationCapable {

    private static final Set<Annotation> QUALIFIERS = new HashSet<>();

    static {
        QUALIFIERS.add(new InjectConfigLiteral());
    }

    private final BeanManager bm;

    private final Class<?> clazz;

    /**
     * only access via {@link #getConfig()}.
     */
    private Gestalt config;

    public GestaltConfigInjectionBean(BeanManager bm, Class<?> clazz) {
        this.bm = bm;
        this.clazz = clazz;
    }

    @Override
    public Set<InjectionPoint> getInjectionPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getBeanClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public T create(CreationalContext<T> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gestalt getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy(T instance, CreationalContext<T> context) {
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

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class InjectConfigLiteral extends AnnotationLiteral<InjectConfig> implements InjectConfig {

        @Override
        public String path() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String defaultValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
