package org.github.gestalt.config.decoder;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.exceptions.GestaltConfigurationException;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.ConfigNodeService;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.path.mapper.PathMapper;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.token.ArrayToken;
import org.github.gestalt.config.token.Token;
import org.github.gestalt.config.utils.CollectionUtils;
import org.github.gestalt.config.utils.GResultOf;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contains all decoders and functionality interact and decode a node.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class DecoderRegistry implements DecoderService {

    private static final System.Logger logger = System.getLogger(DecoderRegistry.class.getName());

    private final ConfigNodeService configNodeService;

    private final SentenceLexer lexer;

    private List<Decoder<?>> decoders = new ArrayList<>();

    private List<PathMapper> pathMappers;

    /**
     * Constructor to build Decoder Registry.
     *
     * @param decoders          list of all supported decoders
     * @param configNodeService config node service that holds the config nodes.
     * @param lexer             sentence lexer to decode
     * @param pathMappers       path mappers to test
     * @throws GestaltConfigurationException any configuration exceptions for empty parameters.
     */
    public DecoderRegistry(List<Decoder<?>> decoders, ConfigNodeService configNodeService, SentenceLexer lexer, List<PathMapper> pathMappers) throws GestaltConfigurationException {
        if (configNodeService == null) {
            throw new GestaltConfigurationException("ConfigNodeService can not be null");
        }
        this.configNodeService = configNodeService;
        if (lexer == null) {
            throw new GestaltConfigurationException("SentenceLexer can not be null");
        }
        this.lexer = lexer;
        if (pathMappers == null || pathMappers.isEmpty()) {
            throw new GestaltConfigurationException("pathMappers can not be null or empty");
        } else {
            this.pathMappers = CollectionUtils.buildOrderedConfigPriorities(pathMappers, false);
        }
        if (decoders == null || decoders.isEmpty()) {
            throw new GestaltConfigurationException("Decoder list was null or empty");
        } else {
            this.decoders.addAll(decoders);
        }
    }

    @Override
    public void addDecoders(List<Decoder<?>> addDecoders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Decoder<?>> getDecoders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDecoders(List<Decoder<?>> decoders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PathMapper> getPathMappers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPathMappers(List<PathMapper> pathMappers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get a decode for a specific class.
     *
     * @param klass TypeCapture class to search for a decoder
     * @param <T>   the generic type of the class
     * @return a list of decoders that match the class
     */
    @SuppressWarnings("rawtypes")
    <T> List<Decoder> getDecoderForClass(String path, Tags tags, ConfigNode configNode, TypeCapture<T> klass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> GResultOf<T> decodeNode(String path, Tags tags, String configNode, TypeCapture<T> klass, DecoderContext decoderContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public <T> GResultOf<T> decodeNode(String path, Tags tags, ConfigNode configNode, TypeCapture<T> klass, DecoderContext decoderContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> getNextNode(String path, String nextPath, ConfigNode configNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> getNextNode(String path, int nextIndex, ConfigNode configNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
