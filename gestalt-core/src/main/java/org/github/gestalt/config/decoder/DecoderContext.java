package org.github.gestalt.config.decoder;

import org.github.gestalt.config.Gestalt;
import org.github.gestalt.config.entity.GestaltConfig;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import java.util.Objects;

/**
 * Contains all context information needed by the decoder.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class DecoderContext {

    private final DecoderService decoderService;

    private final Gestalt gestalt;

    private final SentenceLexer defaultLexer;

    private final SecretConcealer secretConcealer;

    private final GestaltConfig gestaltConfig;

    public DecoderContext(DecoderService decoderService, Gestalt gestalt, SecretConcealer secretConcealer, SentenceLexer defaultLexer) {
        this(decoderService, gestalt, secretConcealer, defaultLexer, null);
    }

    public DecoderContext(DecoderService decoderService, Gestalt gestalt, SecretConcealer secretConcealer, SentenceLexer defaultLexer, GestaltConfig gestaltConfig) {
        this.decoderService = decoderService;
        this.gestalt = gestalt;
        this.secretConcealer = secretConcealer;
        this.defaultLexer = defaultLexer;
        this.gestaltConfig = gestaltConfig;
    }

    public DecoderService getDecoderService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Gestalt getGestalt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SecretConcealer getSecretConcealer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SentenceLexer getDefaultLexer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GestaltConfig getGestaltConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
