package org.github.gestalt.config.token;

import java.util.Objects;

/**
 * Token that stores an objects by name.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ObjectToken extends Token {

    private final String name;

    /**
     * Create an Object Token with a name.
     *
     * @param name name of the object
     */
    public ObjectToken(String name) {
        this.name = name;
    }

    /**
     * Get the name of the Object Token.
     *
     * @return the name of the Object Token
     */
    public String getName() {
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
