package org.github.gestalt.config.processor.config.annotation;

import org.github.gestalt.config.metadata.IsEncryptedMetadata;
import org.github.gestalt.config.metadata.IsNoCacheMetadata;
import org.github.gestalt.config.metadata.IsSecretMetadata;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.utils.GResultOf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EncryptionAnnotationMetadataTransform implements AnnotationMetadataTransform {

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<Map<String, List<MetaDataValue<?>>>> annotationTransform(String name, String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
