package org.github.gestalt.config.lexer;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.token.Token;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.PathUtil;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Class to convert a sentence to tokens
 * This class is fully customizable by passing in your own tokenizer and evaluator functions.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public abstract class SentenceLexer {

    /**
     * Return the deliminator that we use to represent a normalized path.
     * Ie how we want to display a path being rebuilt from the config tree
     *
     * @return the deliminator
     */
    public abstract String getNormalizedDeliminator();

    /**
     * Return the deliminator that we use to represent a normalized opening tag for an array.
     *
     * @return the deliminator that we use to represent a normalized opening tag for an array
     */
    public abstract String getNormalizedArrayOpenTag();

    /**
     * Return the deliminator that we use to represent a normalized closing tag for an array.
     *
     * @return the deliminator that we use to represent a normalized closing tag for an array
     */
    public abstract String getNormalizedArrayCloseTag();

    /**
     * Return the deliminator that we use to represent a normalized map separator.
     *
     * @return the deliminator that we use to represent a normalized map separator
     */
    public abstract String getNormalizedMapTag();

    /**
     * Return the deliminator that we use split apart a path. Ie what we turn all configurations into.
     *
     * @return the deliminator
     */
    public abstract String getDeliminator();

    /**
     * Takes in a string representation of a path. Ie abc.def or ABC_DEF then returns each element separated by the delimiter
     *
     * @param sentence the sentence to tokenize
     * @return list of tokenized strings from sentance.
     */
    public abstract List<String> tokenizer(String sentence);

    /**
     * Takes in an elements such as abc or def[3] then converts it into a Token.
     *
     * @param word     The First string in the method params is the word in the string we are evaluating
     * @param sentence second string in the method params is the path the word is in.
     * @return GResultOf list of tokens from a word.
     */
    protected abstract GResultOf<List<Token>> evaluator(String word, String sentence);

    /**
     * Takes a sentence and normalize it so we can match tokens from all various systems.
     *
     * @param sentence input sentence to normalize
     * @return a normalized sentence.
     */
    public abstract String normalizeSentence(String sentence);

    /**
     * Scan a string a provide a list of tokens.
     *
     * @param sentence sentence to scan
     * @return list of token
     */
    public GResultOf<List<Token>> scan(String sentence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
