package org.github.gestalt.config.security.encrypted;

import org.github.gestalt.config.lexer.PathLexer;
import org.github.gestalt.config.lexer.SentenceLexer;
import org.github.gestalt.config.metadata.MetaDataValue;
import org.github.gestalt.config.node.ConfigNode;
import org.github.gestalt.config.node.LeafNode;
import org.github.gestalt.config.node.NodeType;
import org.github.gestalt.config.secret.rules.SecretConcealer;
import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * Temporary leaf node that holds a decorated leaf node.
 * Once the leaf value has been read the accessCount times, it will release the decorated node by setting it to null.
 * Eventually the decorated node should be garbage collected. but while waiting for GC it may still be found in memory.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class EncryptedLeafNode extends LeafNode {

    private static final System.Logger logger = System.getLogger(EncryptedSecretConfigNodeProcessor.class.getName());

    public static final String ENCRYPTION_ALGORITHM = "AES/GCM/NoPadding";

    public static final int GCM_TAG_LENGTH = 16;

    public static final int GCM_IV_LENGTH = 12;

    private final SecretKey skey;

    private final byte[] encryptedData;

    public EncryptedLeafNode(byte[] encryptedData, SecretKey skey, Map<String, List<MetaDataValue<?>>> metaData) throws IllegalBlockSizeException, BadPaddingException {
        super("", metaData);
        this.skey = skey;
        this.encryptedData = encryptedData;
    }

    /**
     * Duplicate the encrypted node and generate a new encrypted node with the new value.
     *
     * @param value new value for leaf
     * @return new non-encrypted leaf.
     */
    @Override
    public LeafNode duplicate(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String decryptGcm(SecretKey skey, byte[] ciphertext) throws BadPaddingException, IllegalBlockSizeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Since we need to decrypt the data, still go through the standard getValue.
     *
     * @return the value for the node decrypted.
     */
    @Override
    public Optional<String> getValueInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeType getNodeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigNode> getIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigNode> getKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String printer(String path, SecretConcealer secretConcealer, SentenceLexer lexer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
