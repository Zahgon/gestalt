package org.github.gestalt.config.cdi;

import org.github.gestalt.config.Gestalt;

public final class GestaltConfigProvider {

    private static volatile Gestalt gestalt = null;

    private GestaltConfigProvider() {
    }

    public static void registerGestalt(Gestalt regGestalt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Gestalt getGestaltConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void unRegisterGestalt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
