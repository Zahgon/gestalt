package org.github.gestalt.config.utils;

import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.token.ArrayToken;
import org.github.gestalt.config.token.ObjectToken;
import org.github.gestalt.config.token.TagToken;
import org.github.gestalt.config.token.Token;
import java.util.List;

/**
 * Utility class for paths.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class PathUtil {

    private PathUtil() {
    }

    /**
     * Returns the path for a list of tokens.
     *
     * @param lexer  lexer used to get the delimiter to build the path
     * @param tokens list of tokens on the path.
     * @return the path built from the tokens
     */
    public static String toPath(SentenceLexer lexer, List<Token> tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * used to generate a path with the next key in the format path.key .
     *
     * @param lexer lexer used to get the delimiter to build the path
     * @param path  current path
     * @param key   current key
     * @return path for key
     */
    public static String pathForKey(SentenceLexer lexer, String path, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * used to generate a path with the next key in the format path.v1.v2 for a list of keys.
     *
     * @param lexer     lexer used to get the delimiter to build the path
     * @param path      current path
     * @param pathParts parts of the path to append to the root path.
     * @return combined path.
     */
    public static String pathForKey(SentenceLexer lexer, String path, List<String> pathParts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * used to generate a path wit the next index in the format path[index] .
     *
     * @param lexer lexer used to get the delimiter to build the path
     * @param path  current path
     * @param index current index
     * @return path for index
     */
    public static String pathForIndex(SentenceLexer lexer, String path, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * used to generate the next index in the format [index] .
     *
     * @param lexer lexer used to get the delimiter to build the path
     * @param index current index
     * @return path for index
     */
    public static String forIndex(SentenceLexer lexer, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
