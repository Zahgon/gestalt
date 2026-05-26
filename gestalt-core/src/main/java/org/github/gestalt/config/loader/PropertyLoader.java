package org.github.gestalt.config.loader;

import org.github.gestalt.config.entity.ConfigNodeContainer;
import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.MapNode;
import org.github.gestalt.config.parser.ConfigParser;
import org.github.gestalt.config.parser.MapConfigParser;
import org.github.gestalt.config.source.ConfigSourcePackage;
import org.github.gestalt.config.source.SystemPropertiesConfigSource;
import org.github.gestalt.config.utils.GResultOf;
import org.github.gestalt.config.utils.Pair;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * Loads from a property files from multiple sources, such as a file.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class PropertyLoader implements ConfigLoader {

    public static List<String> DEFAULT_ACCEPTS = List.of("properties", "props", SystemPropertiesConfigSource.SYSTEM_PROPERTIES);

    private ConfigParser parser;

    private SentenceLexer lexer;

    private final boolean isDefault;

    private List<String> acceptsFormats;

    private final boolean isAcceptsDefault;

    /**
     * Construct a default property loader using the default path lexer for "." separated paths.
     */
    public PropertyLoader() {
        this(new PathLexer(), new MapConfigParser(), true, DEFAULT_ACCEPTS, true);
    }

    /**
     * Construct a property loader providing a lexer and a config parser.
     *
     * @param lexer  SentenceLexer to create tokens for the path.
     * @param parser Parser for the property files
     */
    public PropertyLoader(SentenceLexer lexer, ConfigParser parser) {
        this(lexer, parser, false, DEFAULT_ACCEPTS, true);
    }

    /**
     * @param lexer          SentenceLexer to create tokens for the path.
     * @param parser         Parser for the property files
     * @param acceptsFormats the types of formats the Property Loader accepts.
     */
    public PropertyLoader(SentenceLexer lexer, ConfigParser parser, List<String> acceptsFormats) {
        this(lexer, parser, false, acceptsFormats, false);
    }

    private PropertyLoader(SentenceLexer lexer, ConfigParser parser, boolean isDefault, List<String> acceptsFormats, boolean isAcceptsDefault) {
        Objects.requireNonNull(lexer, "PropertyLoader SentenceLexer should not be null");
        Objects.requireNonNull(parser, "PropertyLoader ConfigParser should not be null");
        Objects.requireNonNull(acceptsFormats, "PropertyLoader accepts should not be null");
        this.lexer = lexer;
        this.parser = parser;
        this.isDefault = isDefault;
        this.acceptsFormats = acceptsFormats;
        this.isAcceptsDefault = isAcceptsDefault;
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
}
