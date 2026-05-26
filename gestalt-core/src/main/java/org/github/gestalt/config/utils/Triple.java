package org.github.gestalt.config.utils;

import java.util.Objects;

/**
 * A simple class that holds a pair of values. There are many implementations of this but i didnt want to pull in
 * another library only for a simple class.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class Triple<A, B, C> {

    private final A first;

    private final B second;

    private final C third;

    /**
     * Create a pair of values.
     *
     * @param first  first of Triple
     * @param second second of Triple
     * @param third  third of a Triple
     */
    public Triple(A first, B second, C third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    /**
     * Get the first of the Triple.
     *
     * @return first of the Triple
     */
    public A getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the second of the Triple.
     *
     * @return second of the Triple
     */
    public B getSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the third of the Triple.
     *
     * @return third of the Triple
     */
    public C getThird() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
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
