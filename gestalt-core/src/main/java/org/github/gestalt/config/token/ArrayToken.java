package org.github.gestalt.config.token;

import java.util.Objects;

/**
 * Token for an array that has an index.
 * Must be a positive number
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ArrayToken extends Token {

    private final int index;

    /**
     * Must be a positive number.
     *
     * @param index for the array token
     */
    public ArrayToken(int index) {
        this.index = index;
    }

    /**
     * array index for this token.
     *
     * @return index
     */
    public int getIndex() {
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
