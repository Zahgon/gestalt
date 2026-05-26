package org.github.gestalt.config.integration;

import org.github.gestalt.config.Gestalt;
import org.github.gestalt.config.builder.GestaltBuilder;
import org.github.gestalt.config.exceptions.GestaltException;
import org.github.gestalt.config.source.*;
import org.junit.jupiter.api.Assertions;

/**
 * @author Colin Redmond (c) 2024.
 */
public class MainOverride {

    // for this to work you need to set the following VM Options
    // -Dhttp.pool.maxTotal=200 -Dhttp.pool.maxPerRoute=50
    public static void main(String[] args) throws GestaltException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
