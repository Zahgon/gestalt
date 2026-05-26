package org.github.gestalt.config.decoder;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.node.*;
import org.github.gestalt.config.reflect.TypeCapture;
import org.github.gestalt.config.tag.Tags;
import org.github.gestalt.config.utils.ClassUtils;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.Pair;
import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Stream;
import static java.lang.System.Logger.Level.TRACE;
import static org.github.gestalt.config.utils.PathUtil.*;

/**
 * Decode a Map. Assumes that the key is a simple class that can be decoded from a single string. ie a Boolean, String, Int.
 * The value can be any type we can decode.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class MapDecoder implements Decoder<Map<?, ?>> {

    private static final System.Logger logger = System.getLogger(MapDecoder.class.getName());

    Class<?> sequencedMap;

    Map<Class<?>, Supplier<Map>> supplierMap = new HashMap<>();

    public MapDecoder() {
        supplierMap.put(Map.class, HashMap::new);
        supplierMap.put(HashMap.class, HashMap::new);
        supplierMap.put(TreeMap.class, TreeMap::new);
        supplierMap.put(LinkedHashMap.class, LinkedHashMap::new);
        try {
            sequencedMap = Class.forName("java.util.SequencedMap");
            supplierMap.put(sequencedMap, LinkedHashMap::new);
        } catch (ClassNotFoundException e) {
            sequencedMap = null;
            logger.log(TRACE, "Unable to find class java.util.SequencedMap, SequencedMapDecoder disabled");
        }
    }

    @Override
    public Priority priority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canDecode(String path, Tags tags, ConfigNode node, TypeCapture<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public GResultOf<Map<?, ?>> decode(String path, Tags tags, ConfigNode node, TypeCapture<?> type, DecoderContext decoderContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<Map.Entry<String, ConfigNode>> convertMapToStream(String path, Map.Entry<String, ConfigNode> entry, DecoderContext decoderContext) {
        SentenceLexer lexer = decoderContext.getDefaultLexer();
        // if the key or entry is null, return the current entry and let later code deal with the null value.
        if (path == null || entry.getValue() == null) {
            return Stream.of(entry);
        } else if (entry.getValue() instanceof MapNode) {
            MapNode node = (MapNode) entry.getValue();
            return node.getMapNode().entrySet().stream().flatMap(it -> convertMapToStream(pathForKey(lexer, path, it.getKey()), it, decoderContext));
        } else if (entry.getValue() instanceof ArrayNode) {
            ArrayNode node = (ArrayNode) entry.getValue();
            Stream<Map.Entry<String, ConfigNode>> stream = Stream.of();
            List<ConfigNode> nodes = node.getArray();
            for (int i = 0; i < nodes.size(); i++) {
                stream = Stream.concat(stream, convertMapToStream(pathForIndex(lexer, path, i), Map.entry(forIndex(lexer, i), nodes.get(i)), decoderContext));
            }
            return stream;
        } else if (entry.getValue() instanceof LeafNode) {
            return Stream.of(Map.entry(path, entry.getValue()));
        } else {
            return Stream.of();
        }
    }
}
