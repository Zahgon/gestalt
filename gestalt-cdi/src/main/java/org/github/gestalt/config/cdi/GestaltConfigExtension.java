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

import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.spi.*;
import jakarta.enterprise.inject.spi.configurator.AnnotatedTypeConfigurator;
import jakarta.enterprise.util.Nonbinding;
import jakarta.inject.Provider;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import static org.github.gestalt.config.cdi.GestaltConfigProducer.isClassHandledByConfigProducer;

/**
 * CDI Extension to produces Config bean.
 *
 * <p>Based on <a href="https://github.com/smallrye/smallrye-config/tree/3.1.1/cdi">...</a>
 *
 * @author <a href="http://jmesnil.net/">Jeff Mesnil</a> (c) 2017 Red Hat inc.
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class GestaltConfigExtension implements Extension {

    private final Set<InjectionPoint> configPropertyInjectionPoints = new HashSet<>();

    /**
     * ConfigProperties for SmallRye Config.
     */
    private final Set<ConfigClassWithPrefix> configProperties = new HashSet<>();

    /**
     * ConfigProperties for CDI.
     */
    private final Set<ConfigClassWithPrefix> configPropertiesBeans = new HashSet<>();

    protected void beforeBeanDiscovery(@Observes BeforeBeanDiscovery bbd, BeanManager bm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processConfigProperties(@Observes @WithAnnotations(InjectConfigs.class) ProcessAnnotatedType<?> processAnnotatedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processConfigInjectionPoints(@Observes ProcessInjectionPoint<?, ?> pip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void registerCustomBeans(@Observes AfterBeanDiscovery abd, BeanManager bm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void result(@Observes AfterDeploymentValidation adv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Set<InjectionPoint> getConfigPropertyInjectionPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConfigClassWithPrefix configClassWithPrefix(Class<?> klass, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
