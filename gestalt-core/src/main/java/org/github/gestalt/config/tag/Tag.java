package org.github.gestalt.config.tag;

import java.util.Objects;

/**
 * Represents a tag that can be applied to data.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class Tag {

    private final String key;

    private final String value;

    private Tag(String key, String value) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        this.key = key;
        this.value = value;
    }

    /**
     * Create a tag from a key and value.
     *
     * @param key   the key for the tag
     * @param value the value of the tag
     * @return the new tag
     */
    public static Tag of(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create and return a new tag of type profile with value.
     *
     * @param value the profile
     * @return tags with the profile
     */
    public static Tag profile(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create and return a new tag of type environment with value.
     *
     * @param value the environment
     * @return tags with the environment
     */
    public static Tag environment(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the key for the tag.
     *
     * @return the key
     */
    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the value for the tag.
     *
     * @return the value
     */
    public String getValue() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
