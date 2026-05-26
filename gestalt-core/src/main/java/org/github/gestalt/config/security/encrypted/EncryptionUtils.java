package org.github.gestalt.config.security.encrypted;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public final class EncryptionUtils {

    public static final String ENCRYPTION_ALGORITHM = "AES/GCM/NoPadding";

    public static final int GCM_TAG_LENGTH = 16;

    public static final int GCM_IV_LENGTH = 12;

    private EncryptionUtils() {
    }

    public static SecretKey generateKey(int n) throws NoSuchAlgorithmException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] encryptGcm(SecretKey skey, String plaintext) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
