package org.github.gestalt.config.token;

import java.util.Objects;

/**
 * A Token for a Tag.
 * Not currently used.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class TagToken extends Token {

    private final String tag;

    private final String value;

    /**
     * constructor.
     *
     * @param tag   tag name
     * @param value tag value
     */
    public TagToken(String tag, String value) {
        this.tag = tag;
        this.value = value;
    }

    /**
     * Get the tag name.
     *
     * @return tag name
     */
    public String getTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get Tag value.
     *
     * @return Tag Value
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
}
