package org.github.gestalt.config.node;

import org.github.gestalt.config.entity.ConfigNodeContainer;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorManager;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorService;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.token.ArrayToken;
import org.github.gestalt.config.token.ObjectToken;
import org.github.gestalt.config.token.Token;
import org.github.gestalt.config.utils.CollectionUtils;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.PathUtil;
import java.util.*;
import java.util.concurrent.locks.StampedLock;
import java.util.stream.Collectors;
import static org.github.gestalt.config.utils.GResultOf.resultOf;

/**
 * Holds and manages config nodes.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class ConfigNodeManager implements ConfigNodeService {

    private final List<ConfigNodeContainer> configNodes = new ArrayList<>();

    // We store the node roots by tags. The default will be an empty Tags.
    private final LinkedHashMap<Tags, ConfigNode> roots = new LinkedHashMap<>();

    // lock to ensure we are thread safe.
    private final StampedLock lock = new StampedLock();

    private final ConfigNodeTagResolutionStrategy configNodeTagResolutionStrategy;

    // Sentence Lexer used to build a normalized path.
    private final SentenceLexer lexer;

    private final ConfigNodeProcessorService configNodeProcessorService;

    public ConfigNodeManager() {
        this(new EqualTagsWithDefaultTagResolutionStrategy(), new ConfigNodeProcessorManager(List.of(), List.of(), new PathLexer()), new PathLexer());
    }

    /**
     * Constructor that takes a sentence Lexer to build a normalized path. Allows an override of the configNodeResolutionStrategy.
     *
     * @param configNodeTagResolutionStrategy how to resolve the config nodes to search.
     * @param configNodeProcessorService processor applied to the nodes after building the tree.
     * @param lexer                        sentence Lexer to build a normalized path.
     */
    public ConfigNodeManager(ConfigNodeTagResolutionStrategy configNodeTagResolutionStrategy, ConfigNodeProcessorService configNodeProcessorService, SentenceLexer lexer) {
        this.configNodeTagResolutionStrategy = configNodeTagResolutionStrategy;
        this.configNodeProcessorService = configNodeProcessorService;
        this.lexer = lexer;
    }

    @Override
    public GResultOf<ConfigNode> addNode(ConfigNodeContainer newNode) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("ModifyCollectionInEnhancedForLoop")
    public GResultOf<Boolean> processConfigNodes() throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> reloadNode(ConfigNodeContainer reloadNode) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ValidationError> validateNode(ConfigNode node) {
        return validateNode("", node);
    }

    private List<ValidationError> validateNode(String path, ConfigNode node) {
        if (node instanceof ArrayNode) {
            return validateArrayNode(path, (ArrayNode) node);
        } else if (node instanceof MapNode) {
            return validateMapNode(path, (MapNode) node);
        } else if (node instanceof LeafNode) {
            return validateLeafNode(path, (LeafNode) node);
        } else {
            return Collections.singletonList(new ValidationError.UnknownNodeType(path, node.getClass().getName()));
        }
    }

    private List<ValidationError> validateArrayNode(String path, ArrayNode node) {
        int size = node.size();
        List<ValidationError> errors = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            var valueOptional = node.getIndex(i);
            if (valueOptional.isEmpty()) {
                errors.add(new ValidationError.ArrayMissingIndex(i, path));
            } else {
                String nextPath = PathUtil.pathForIndex(lexer, path, i);
                errors.addAll(validateNode(nextPath, valueOptional.get()));
            }
        }
        return errors;
    }

    private List<ValidationError> validateMapNode(String path, MapNode node) {
        List<ValidationError> errors = new ArrayList<>();
        node.getMapNode().forEach((key, value) -> {
            if (key == null) {
                errors.add(new ValidationError.EmptyNodeNameProvided(path));
            } else if (value == null) {
                errors.add(new ValidationError.EmptyNodeValueProvided(path, key));
            } else {
                String nextPath = PathUtil.pathForKey(lexer, path, key);
                errors.addAll(validateNode(nextPath, value));
            }
        });
        return errors;
    }

    private List<ValidationError> validateLeafNode(String path, LeafNode node) {
        List<ValidationError> errors = new ArrayList<>();
        if (node == null) {
            errors.add(new ValidationError.LeafNodesIsNull(path));
        } else if (node.getValue().isEmpty()) {
            errors.add(new ValidationError.LeafNodesHaveNoValues(path));
        }
        return errors;
    }

    @Override
    public GResultOf<ConfigNode> navigateToNode(String path, List<Token> tokens, Tags tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GResultOf<ConfigNode> navigateToNodeInternal(String path, List<Token> tokens, Tags tags) {
        List<GResultOf<ConfigNode>> rootNodes = configNodeTagResolutionStrategy.rootsToSearch(roots, tags);
        // if there is only one root node.
        if (rootNodes.isEmpty()) {
            return GResultOf.errors(new ValidationError.NoResultsFoundForNode(path, MapNode.class, "navigating to node"));
        } else if (rootNodes.size() == 1) {
            if (rootNodes.get(0).hasResults()) {
                // return the node found for the root.
                return navigateToPathForNode(path, tokens, rootNodes.get(0).results());
            } else {
                return rootNodes.get(0);
            }
        }
        GResultOf<ConfigNode> firstNode = navigateToPathForNode(path, tokens, rootNodes.get(0).results());
        return rootNodes.subList(1, rootNodes.size()).stream().reduce(firstNode, (partial, element) -> {
            if (element.hasResults()) {
                var currentNode = navigateToPathForNode(path, tokens, element.results());
                if (currentNode.hasResults() && partial != null && partial.hasResults()) {
                    return MergeNodes.mergeNodes(path, lexer, partial.results(), currentNode.results());
                } else if (partial != null && partial.hasResults()) {
                    return partial;
                } else if (currentNode.hasResults()) {
                    return currentNode;
                }
            }
            return partial;
        });
    }

    private GResultOf<ConfigNode> navigateToPathForNode(String path, List<Token> tokens, ConfigNode currentNode) {
        List<ValidationError> errors = new ArrayList<>();
        ConfigNode nextNode = currentNode;
        for (Token token : tokens) {
            GResultOf<ConfigNode> result = navigateToNextNode(path, token, nextNode);
            // if there are errors, add them to the error list and do not add the merge results
            if (result.hasErrors()) {
                return GResultOf.errors(result.getErrors());
            }
            if (result.hasResults()) {
                nextNode = result.results();
            } else {
                errors.add(new ValidationError.NoResultsFoundForNode(path, MapNode.class, "navigating to node"));
            }
        }
        return resultOf(nextNode, errors);
    }

    @Override
    public GResultOf<ConfigNode> navigateToNextNode(String path, Token token, ConfigNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> navigateToNextNode(String path, List<Token> tokens, final ConfigNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String debugPrintRoot(Tags tags, SecretConcealer secretConcealer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String debugPrintRoot(SecretConcealer secretConcealer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
