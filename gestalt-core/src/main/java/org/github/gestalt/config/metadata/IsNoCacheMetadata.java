package org.github.gestalt.config.metadata;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IsNoCacheMetadata extends MetaDataValue<Boolean> {

    public static String NO_CACHE = "noCache";

    public IsNoCacheMetadata(Boolean value) {
        super(value);
    }

    @Override
    public String keyValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<MetaDataValue<?>>> rollup(Map<String, List<MetaDataValue<?>>> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
