package org.github.gestalt.config.loader;

import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.parser.ConfigParser;

/**
 * Gestalt module config for the Map Loader Module builder.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class MapConfigLoaderModuleConfigBuilder {

    private ConfigParser parser;

    private SentenceLexer lexer;

    private MapConfigLoaderModuleConfigBuilder() {
    }

    public static MapConfigLoaderModuleConfigBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the Config Parse to use with the Map Loader module.
     * Used to converts the Map to a config tree.
     *
     * @param parser the Config Parse
     * @return Config Parse
     */
    public MapConfigLoaderModuleConfigBuilder setConfigParser(ConfigParser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * set the SentenceLexer for the Map Loader module, used to build paths into tokens.
     *
     * @param lexer SentenceLexer for the Map Loader module.
     * @return the SentenceLexer
     */
    public MapConfigLoaderModuleConfigBuilder setLexer(SentenceLexer lexer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MapConfigLoaderModuleConfig build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
