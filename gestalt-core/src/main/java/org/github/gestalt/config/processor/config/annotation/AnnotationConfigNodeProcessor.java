package org.github.gestalt.config.processor.config.annotation;

import org.github.gestalt.config.annotations.ConfigPriority;
import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.processor.config.ConfigNodeProcessor;
import org.github.gestalt.config.processor.config.ConfigNodeProcessorConfig;
import org.github.gestalt.config.utils.GResultOf;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Processor that scans nodes to find annotations in the format @{myAnnotation} then adds the annotations as metadata to the config node.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
@ConfigPriority(100)
public class AnnotationConfigNodeProcessor implements ConfigNodeProcessor {

    public static final String DEFAULT_ANNOTATION_REGEX = "^(?<annotation>\\w+)(:(?<parameter>.+?))?$";

    private final Map<String, AnnotationMetadataTransform> annotationMetadataTransforms = new HashMap<>();

    private String openingToken = "@{";

    private String closingToken = "}";

    private int openingTokenSize = openingToken.length();

    private int closingTokenSize = closingToken.length();

    private Pattern pattern = Pattern.compile(DEFAULT_ANNOTATION_REGEX);

    private boolean annotationTrimWhiteSpace = true;

    public AnnotationConfigNodeProcessor() {
        ServiceLoader<AnnotationMetadataTransform> loader = ServiceLoader.load(AnnotationMetadataTransform.class);
        loader.forEach(it -> annotationMetadataTransforms.put(it.name(), it));
    }

    public AnnotationConfigNodeProcessor(List<AnnotationMetadataTransform> annotationMetadataList) {
        annotationMetadataTransforms.putAll(annotationMetadataList.stream().collect(Collectors.toMap(AnnotationMetadataTransform::name, Function.identity())));
    }

    @Override
    public void applyConfig(ConfigNodeProcessorConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<ConfigNode> process(String path, ConfigNode currentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
