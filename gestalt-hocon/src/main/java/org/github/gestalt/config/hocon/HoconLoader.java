package org.github.gestalt.config.hocon;

import com.typesafe.config.*;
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
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Loads from a hocon files from multiple sources, such as a file.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class HoconLoader implements ConfigLoader {

    private final boolean isDefault;

    private ConfigParseOptions configParseOptions;

    private SentenceLexer lexer;

    /**
     * Default constructor for HoconLoader that uses the default ConfigParseOptions.
     */
    public HoconLoader() {
        this(ConfigParseOptions.defaults(), new PathLexer(), true);
    }

    /**
     * Constructor for HoconLoader that accepts a ConfigParseOptions.
     *
     * @param configParseOptions options for the Hocon parsing
     * @param lexer              the lexer to normalize paths.
     */
    public HoconLoader(ConfigParseOptions configParseOptions, SentenceLexer lexer) {
        this(configParseOptions, lexer, false);
    }

    private HoconLoader(ConfigParseOptions configParseOptions, SentenceLexer lexer, boolean isDefault) {
        Objects.requireNonNull(lexer, "HoconLoader SentenceLexer should not be null");
        Objects.requireNonNull(configParseOptions, "HoconLoader ConfigParseOptions should not be null");
        this.configParseOptions = configParseOptions;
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

    private GResultOf<ConfigNode> buildConfigTree(String path, ConfigValue configObject) {
        switch(configObject.valueType()) {
            case LIST:
                return buildArrayConfigTree(path, (ConfigList) configObject);
            case OBJECT:
                return buildObjectConfigTree(path, (ConfigObject) configObject);
            case STRING:
            case BOOLEAN:
            case NUMBER:
                return GResultOf.result(new LeafNode(configObject.unwrapped().toString()));
            case NULL:
                return GResultOf.errors(new ValidationError.NoResultsFoundForPath(path));
            default:
                return GResultOf.errors(new ValidationError.UnknownNodeTypeDuringLoad(path, configObject.valueType().name()));
        }
    }

    private String normalizeSentence(String sentence) {
        return lexer.normalizeSentence(sentence);
    }

    private List<String> tokenizer(String sentence) {
        return lexer.tokenizer(sentence);
    }

    private GResultOf<ConfigNode> buildArrayConfigTree(String path, ConfigList configList) {
        List<ValidationError> errors = new ArrayList<>();
        List<ConfigNode> array = new ArrayList<>();
        AtomicInteger index = new AtomicInteger(0);
        configList.forEach(it -> {
            String currentPath = PathUtil.pathForIndex(lexer, path, index.getAndIncrement());
            GResultOf<ConfigNode> node = buildConfigTree(currentPath, it);
            errors.addAll(node.getErrors());
            if (!node.hasResults()) {
                errors.add(new ValidationError.NoResultsFoundForPath(currentPath));
            } else {
                array.add(node.results());
            }
        });
        ConfigNode arrayNode = new ArrayNode(array);
        return GResultOf.resultOf(arrayNode, errors);
    }

    private GResultOf<ConfigNode> buildObjectConfigTree(String path, ConfigObject configObject) {
        List<ValidationError> errors = new ArrayList<>();
        Map<String, ConfigNode> mapNode = new LinkedHashMap<>();
        configObject.forEach((key, value) -> {
            List<String> tokenList = tokenizer(key);
            tokenList = tokenList.stream().map(this::normalizeSentence).collect(Collectors.toList());
            String currentPath = PathUtil.pathForKey(lexer, path, tokenList);
            GResultOf<ConfigNode> node = buildConfigTree(currentPath, value);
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
        });
        ConfigNode mapConfigNode = new MapNode(mapNode);
        return GResultOf.resultOf(mapConfigNode, errors);
    }
}
