package org.github.gestalt.config.parser;

import org.github.gestalt.config.entity.ConfigValue;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.entity.ValidationLevel;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.node.ArrayNode;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.node.MapNode;
import org.github.gestalt.config.token.ArrayToken;
import org.github.gestalt.config.token.ObjectToken;
import org.github.gestalt.config.token.Token;
import org.github.gestalt.config.utils.CollectionUtils;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.Pair;
import org.github.gestalt.config.utils.PathUtil;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Takes in a tokenized config and returns a config node tree.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class MapConfigParser implements ConfigParser {

    private static final System.Logger logger = System.getLogger(MapConfigParser.class.getName());

    @Override
    public GResultOf<ConfigNode> parse(SentenceLexer lexer, List<Pair<List<Token>, ConfigValue>> configs, boolean failOnErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recursive call to group each section of config that have the same path to this paint until we hit the leaf.
     * Then return the leaf
     * Use the children leaf to build the config tree
     *
     * @param tokens       group of tokens that represent an object Array or Map config node
     * @param index        the depth of the currant group of config lists we are looking at.
     * @param failOnErrors Results can be unpredictable if it continues
     * @return the ConfigNode root for the configurations at this point.
     */
    GResultOf<ConfigNode> buildConfigTree(SentenceLexer lexer, List<Pair<List<Token>, ConfigValue>> tokens, int index, boolean failOnErrors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a list of errors for any array tokens that have an index less than 0.
     *
     * @param tokens      array tokens to result
     * @param index       the index or depth in the tree we are analyzing.
     * @param currentPath the current path.
     * @return list of errors for any array tokens that have an index less than 0
     */
    private List<ValidationError> validateArrayInvalidIndex(List<Pair<List<Token>, ConfigValue>> tokens, int index, String currentPath) {
        return tokens.stream().map(token -> (ArrayToken) token.getFirst().get(index)).filter(arrayToken -> arrayToken.getIndex() < 0).map(arrayToken -> new ValidationError.ArrayInvalidIndex(arrayToken.getIndex(), currentPath)).collect(Collectors.toList());
    }

    private List<ValidationError> validateArrayMissingIndex(List<Pair<List<Token>, ConfigValue>> tokens, int index, String currentPath) {
        // Counts for each array index.
        Map<Integer, Long> arrayIndexCounts = tokens.stream().map(token -> (ArrayToken) token.getFirst().get(index)).filter(arrayToken -> arrayToken.getIndex() >= 0).collect(Collectors.groupingBy(ArrayToken::getIndex, Collectors.counting()));
        // result that we are not missing any index's in the array
        long maxIndex = arrayIndexCounts.keySet().stream().max(Comparator.comparing(Long::valueOf)).orElse(-1);
        return IntStream.rangeClosed(0, Math.toIntExact(maxIndex)).filter(it -> !arrayIndexCounts.containsKey(it)).mapToObj(it -> new ValidationError.ArrayMissingIndex(it, currentPath)).collect(Collectors.toList());
    }

    private List<ValidationError> validateArrayLeafAndNonLeaf(Map<Token, List<Pair<List<Token>, ConfigValue>>> tokensAtIndexGrouped, int index, String currentPath) {
        // Build a list of all path sizes in the current set of tokens.
        List<Integer> pathSizes = tokensAtIndexGrouped.values().stream().flatMap(Collection::stream).map(it -> it.getFirst().size()).filter(it -> it >= index + 1).distinct().collect(Collectors.toList());
        // if any paths are of current index length and we have more than 1, we are both at a leaf and sub-object
        if (pathSizes.contains(index + 1) && pathSizes.size() > 1) {
            return Collections.singletonList(new ValidationError.ArrayLeafAndNotLeaf(pathSizes, currentPath));
        }
        return Collections.emptyList();
    }

    private List<ValidationError> validateArrayDuplicateLeafIndex(Map<Token, List<Pair<List<Token>, ConfigValue>>> tokensAtIndexGrouped, int index, String currentPath) {
        // Is the current tokens all a leaf?
        boolean isLeaf = tokensAtIndexGrouped.values().stream().flatMap(Collection::stream).map(it -> it.getFirst().size()).allMatch(size -> size == index + 1);
        // If we are a leaf
        if (isLeaf) {
            // since the tokensAtIndexGrouped groups tokens that are the same, if there
            // are duplicate they wil be grouped together.
            // So we need to check if any tokens have more than one values.
            List<ArrayToken> arrayIndexCounts = tokensAtIndexGrouped.entrySet().stream().filter(tokens -> tokens.getValue().size() > 1).map(tokens -> (ArrayToken) tokens.getKey()).collect(Collectors.toList());
            return arrayIndexCounts.stream().map(arrayToken -> new ValidationError.ArrayDuplicateIndex(arrayToken.getIndex(), currentPath)).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    // We can not have paths with a different lengths, as this means we are at
    // both a leaf and object for the same group of tokens.
    private List<ValidationError> getPathLengthErrors(List<Pair<List<Token>, ConfigValue>> tokens, int index, String currentPath) {
        List<Pair<List<Token>, ConfigValue>> nodesWithSamePathLengths = tokens.stream().filter(tokenPair -> tokenPair.getFirst().size() < index + 1).collect(Collectors.toList());
        List<ValidationError> errorList = new ArrayList<>();
        if (!nodesWithSamePathLengths.isEmpty()) {
            errorList.add(new ValidationError.PathLengthErrors(currentPath));
        }
        return errorList;
    }
}
