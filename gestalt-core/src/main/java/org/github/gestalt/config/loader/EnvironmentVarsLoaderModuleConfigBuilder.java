package org.github.gestalt.config.loader;

import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.parser.ConfigParser;

/**
 * Gestalt module config for the Environment Variable Module builder.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class EnvironmentVarsLoaderModuleConfigBuilder {

    private ConfigParser parser;

    private SentenceLexer lexer;

    private EnvironmentVarsLoaderModuleConfigBuilder() {
    }

    public static EnvironmentVarsLoaderModuleConfigBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the Config Parse to use with the Environment Variable module.
     * Used to converts the Environment Variables to a config tree.
     *
     * @param parser the Config Parse
     * @return Config Parse
     */
    public EnvironmentVarsLoaderModuleConfigBuilder setConfigParser(ConfigParser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * set the SentenceLexer for the Environment Variable module, used to build paths into tokens.
     *
     * @param lexer SentenceLexer for the Environment Variable module.
     * @return the SentenceLexer
     */
    public EnvironmentVarsLoaderModuleConfigBuilder setLexer(SentenceLexer lexer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentVarsLoaderModuleConfig build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
