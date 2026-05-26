package org.github.gestalt.config.processor.config.transform.substitution;

import java.util.List;

/**
 * Nodes to build a substitution tree.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class SubstitutionNode {

    private SubstitutionNode() {
    }

    public static class TextNode extends SubstitutionNode {

        private final String text;

        public TextNode(String text) {
            this.text = text;
        }

        public String getText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class TransformNode extends SubstitutionNode {

        private final List<SubstitutionNode> subNodes;

        public TransformNode(List<SubstitutionNode> subNodes) {
            this.subNodes = subNodes;
        }

        public List<SubstitutionNode> getSubNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
