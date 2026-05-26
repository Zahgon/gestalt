package org.github.gestalt.config.loader;

import org.github.gestalt.config.entity.GestaltModuleConfig;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.parser.ConfigParser;

/**
 * Gestalt module config for the Map Loader Module.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class MapConfigLoaderModuleConfig implements GestaltModuleConfig {

    private final ConfigParser parser;

    private final SentenceLexer lexer;

    /**
     * Gestalt module config for the Map Loader Module.
     *
     * @param parser options for the ConfigParser
     * @param lexer  the lexer to normalize paths.
     */
    public MapConfigLoaderModuleConfig(ConfigParser parser, SentenceLexer lexer) {
        this.parser = parser;
        this.lexer = lexer;
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the Config Parse to use with the Map Loader module.
     *
     * @return Config Parse
     */
    public ConfigParser getConfigParse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get the SentenceLexer for the Map Loader module, used to build paths into tokens.
     *
     * @return the SentenceLexer
     */
    public SentenceLexer getLexer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
