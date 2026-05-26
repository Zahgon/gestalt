package org.github.gestalt.config.yaml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.github.gestalt.config.entity.ConfigNodeContainer;
import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.loader.ConfigLoader;
import org.github.gestalt.config.node.ArrayNode;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.node.MapNode;
import org.github.gestalt.config.source.ConfigSourcePackage;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.PathUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;
import static com.fasterxml.jackson.databind.node.JsonNodeType.MISSING;

/**
 * Loads from a yaml files from multiple sources, such as a file.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class YamlLoader implements ConfigLoader {

    private final boolean isDefault;

    private ObjectMapper objectMapper;

    private SentenceLexer lexer;

    /**
     * Default constructor for YamlLoader that creates a new ObjectMapper with a YAMLFactory registered to it.
     */
    public YamlLoader() {
        this(new ObjectMapper(new YAMLFactory()).findAndRegisterModules(), new PathLexer(), true);
    }

    /**
     * Constructor for YamlLoader that accepts a ObjectMapper.
     *
     * @param objectMapper for loading yaml config, it should have a YAMLFactory registered to it.
     * @param lexer        the lexer to normalize paths.
     */
    public YamlLoader(ObjectMapper objectMapper, SentenceLexer lexer) {
        this(objectMapper, lexer, false);
    }

    public YamlLoader(ObjectMapper objectMapper, SentenceLexer lexer, boolean isDefault) {
        Objects.requireNonNull(lexer, "YamlLoader SentenceLexer should not be null");
        Objects.requireNonNull(objectMapper, "YamlLoader ObjectMapper should not be null");
        this.objectMapper = objectMapper;
        this.lexer = lexer;
        this.isDefault = isDefault;
    }

    @Override
    public void applyConfig(GestaltConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean accepts(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Loads the source with a stream into a java Properties class.
     * Then convert them to a list of pairs with the path and value.
     * Pass these into the ConfigCompiler to build a config node tree.
     *
     * @param sourcePackage source we want to load with this config loader.
     * @return GResultOf config node or errors.
     * @throws GestaltException any errors.
     */
    @Override
    public GResultOf<List<ConfigNodeContainer>> loadSource(ConfigSourcePackage sourcePackage) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GResultOf<ConfigNode> buildConfigTree(String path, JsonNode jsonNode) {
        switch(jsonNode.getNodeType()) {
            case ARRAY:
                return buildArrayConfigTree(path, jsonNode);
            case OBJECT:
            case POJO:
                return buildObjectConfigTree(path, jsonNode);
            case STRING:
            case BINARY:
            case BOOLEAN:
            case NUMBER:
                return GResultOf.result(new LeafNode(jsonNode.asText()));
            case MISSING:
            case NULL:
                return GResultOf.errors(new ValidationError.NoResultsFoundForPath(path));
            default:
                return GResultOf.errors(new ValidationError.UnknownNodeTypeDuringLoad(path, jsonNode.getNodeType().name()));
        }
    }

    private String normalizeSentence(String sentence) {
        return lexer.normalizeSentence(sentence);
    }

    private List<String> tokenizer(String sentence) {
        return lexer.tokenizer(sentence);
    }

    private GResultOf<ConfigNode> buildArrayConfigTree(String path, JsonNode jsonNode) {
        List<ValidationError> errors = new ArrayList<>();
        List<ConfigNode> array = new ArrayList<>();
        int arraySize = jsonNode.size();
        for (int i = 0; i < arraySize; i++) {
            String currentPath = PathUtil.pathForIndex(lexer, path, i);
            JsonNode arrayNodes = jsonNode.get(i);
            GResultOf<ConfigNode> node = buildConfigTree(currentPath, arrayNodes);
            errors.addAll(node.getErrors());
            if (!node.hasResults()) {
                errors.add(new ValidationError.NoResultsFoundForPath(currentPath));
            } else {
                array.add(node.results());
            }
        }
        ConfigNode arrayNode = new ArrayNode(array);
        return GResultOf.resultOf(arrayNode, errors);
    }

    private GResultOf<ConfigNode> buildObjectConfigTree(String path, JsonNode jsonNode) {
        List<ValidationError> errors = new ArrayList<>();
        Map<String, ConfigNode> mapNode = new HashMap<>();
        for (Map.Entry<String, JsonNode> entry : jsonNode.properties()) {
            List<String> tokenList = tokenizer(entry.getKey());
            tokenList = tokenList.stream().map(this::normalizeSentence).collect(Collectors.toList());
            String currentPath = PathUtil.pathForKey(lexer, path, tokenList);
            JsonNode jsonValue = entry.getValue();
            GResultOf<ConfigNode> node = buildConfigTree(currentPath, jsonValue);
            errors.addAll(node.getErrors());
            if (!node.hasResults()) {
                errors.add(new ValidationError.NoResultsFoundForPath(currentPath));
            } else {
                ConfigNode currentNode = node.results();
                for (int i = tokenList.size() - 1; i > 0; i--) {
                    Map<String, ConfigNode> nextMapNode = new HashMap<>();
                    nextMapNode.put(tokenList.get(i), currentNode);
                    currentNode = new MapNode(nextMapNode);
                }
                mapNode.put(tokenList.get(0), currentNode);
            }
        }
        ConfigNode mapConfigNode = new MapNode(mapNode);
        return GResultOf.resultOf(mapConfigNode, errors);
    }
}
