package org.github.gestalt.config.lexer;

/**
 * Builder for the path lexer.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class PathLexerBuilder {

    private String normalizedDelimiter = ".";

    private String normalizedArrayOpenTag = "[";

    private String normalizedArrayCloseTag = "]";

    private String normalizedMapTag = "=";

    private String delimiter = ".";

    private SentenceNormalizer sentenceNormalizer = new LowerCaseSentenceNormalizer();

    private String pathPatternRegex = PathLexer.DEFAULT_EVALUATOR;

    private PathLexerBuilder() {
    }

    public static PathLexerBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * the deliminator that we use to represent a normalized path.
     * Ie how we want to display a path being rebuilt from the config tree.
     *
     * @param normalizedDelimiter deliminator that we use to represent a normalized path.
     * @return the builder
     */
    public PathLexerBuilder setNormalizedDelimiter(String normalizedDelimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * the deliminator that we use to represent a normalized opening tag for an array.
     *
     * @param normalizedArrayOpenTag the deliminator that we use to represent a normalized opening tag for an array.
     * @return the builder
     */
    public PathLexerBuilder setNormalizedArrayOpenTag(String normalizedArrayOpenTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * the deliminator that we use to represent a normalized closing tag for an array.
     *
     * @param normalizedArrayCloseTag the deliminator that we use to represent a normalized closing tag for an array.
     * @return the builder
     */
    public PathLexerBuilder setNormalizedArrayCloseTag(String normalizedArrayCloseTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the deliminator that we use to represent a normalized map separator.
     *
     * @param normalizedMapTag Return the deliminator that we use to represent a normalized map separator.
     * @return the builder
     */
    public PathLexerBuilder setNormalizedMapTag(String normalizedMapTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * the character to split the sentence.
     *
     * @param delimiter the character to split the sentence
     * @return the builder
     */
    public PathLexerBuilder setDelimiter(String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * defines how to normalize a sentence.
     *
     * @param sentenceNormalizer defines how to normalize a sentence.
     * @return the builder
     */
    public PathLexerBuilder setSentenceNormalizer(SentenceNormalizer sentenceNormalizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * a regex with capture groups to decide what kind of token this is. The regex should have a capture group.
     * name = name of the element
     * array = if this element is an array
     * index = the index for the array
     *
     * @param pathPatternRegex path regex
     * @return the builder
     */
    public PathLexerBuilder setPathPatternRegex(String pathPatternRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * build the path lexer.
     *
     * @return the path lexer
     */
    public PathLexer build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
