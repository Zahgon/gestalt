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

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.spi.InjectionPoint;
import org.github.gestalt.config.Gestalt;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

/**
 * CDI producer for {@link Gestalt} bean.
 *
 * <p>Based on <a href="https://github.com/smallrye/smallrye-config/tree/3.1.1/cdi">...</a>
 *
 * @author <a href="http://jmesnil.net/">Jeff Mesnil</a> (c) 2017 Red Hat inc.
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025. (c) 2024.
 */
@ApplicationScoped
public class GestaltConfigProducer {

    public static boolean isClassHandledByConfigProducer(Type requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Produces
    protected Gestalt getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected String produceStringConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Long getLongValue(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Integer getIntegerValue(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Float produceFloatConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Double produceDoubleConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Boolean produceBooleanConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Short produceShortConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Byte produceByteConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected Character produceCharacterConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected <T> Optional<T> produceOptionalConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected <T> Supplier<T> produceSupplierConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected <T> Set<T> producesSetConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected <T> List<T> producesListConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Dependent
    @Produces
    @InjectConfig
    protected <K, V> Map<K, V> producesMapConfigProperty(InjectionPoint ip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
