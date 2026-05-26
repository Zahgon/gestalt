package org.github.gestalt.config.tag;

import org.github.gestalt.config.exceptions.GestaltException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a collection of tags that can be applied to data.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class Tags {

    private static final Tags DEFAULT_TAGS = new Tags(Set.of());

    private final Set<Tag> internalTags;

    private Tags(Set<Tag> tags) {
        this.internalTags = new HashSet<>(tags);
    }

    /**
     * Create an empty collection of tags.
     *
     * @return Tags
     */
    public static Tags of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a tags from a list of tag.
     *
     * @param tags list of tag
     * @return Tags
     */
    public static Tags of(List<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a tags from a set of tag.
     *
     * @param tags set of tag
     * @return Tags
     */
    public static Tags of(Set<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a tags from a varg of tags.
     *
     * @param tag varg of tag
     * @return Tags
     */
    public static Tags of(Tag... tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tags of(Tags... tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a tags from a varg of strings. Must have pairs of key and values where it is key1, value1, key2, value2...
     *
     * @param tagsVarg string vargs
     * @return Tags
     * @throws GestaltException if there is a missmatch in key and value, where we have a key but no value.
     */
    public static Tags of(String... tagsVarg) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tags and(Tag... tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tags and(Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSubsetOf(Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean blankVarargs(Tag[] tags) {
        return tags == null || tags.length == 0 || tags.length == 1 && tags[0] == null;
    }

    /**
     * Create and return a new tag of type profile with value.
     *
     * @param value the profile
     * @return tags with the profile
     */
    public static Tags profile(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create and return a new tag of type profile with value.
     *
     * @param value the profiles
     * @return tags with the profiles
     */
    public static Tags profiles(String... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create and return a new tag of type environment with value.
     *
     * @param value the environment
     * @return tags with the environment
     */
    public static Tags environment(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create and return a new tag of type environment with value.
     *
     * @param value the environments
     * @return tags with the environments
     */
    public static Tags environments(String... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the tags.
     *
     * @return tags
     */
    public Set<Tag> getTags() {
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
