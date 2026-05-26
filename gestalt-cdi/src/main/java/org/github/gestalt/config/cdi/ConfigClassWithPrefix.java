package org.github.gestalt.config.cdi;

import java.util.Objects;

public final class ConfigClassWithPrefix {

    private final Class<?> klass;

    private final String prefix;

    public ConfigClassWithPrefix(Class<?> klass, String prefix) {
        this.klass = klass;
        this.prefix = prefix;
    }

    public static ConfigClassWithPrefix configClassWithPrefix(Class<?> klass, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getKlass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
