package com.sonyericsson.music.common;

import android.text.TextUtils;
import android.util.Base64;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes.dex */
public final class EncryptionUtils {
    protected static final String ENCRYPTION_PREFIX = "!#enc-v1:";
    private final Cipher mCipher;
    private final SecretKey mKey;
    private static final String ENCRYPTION_KEY_BASE64 = ObfuscatorUtils.deobfuscate(new int[]{922746951, 5916672, 6841344, 1442840688, 1191182456, 6375936, 6642176, 838860902, 788529251, 6381824, 5779200, 1090519150, 838860867, 5255168, 5075456, 1509949544, 822083667, 7892736, 4604672, 1828716597, 70, 19456, 6488064, 1023410176, 44});
    private static final EncryptionUtils sInstance = new EncryptionUtils();

    private EncryptionUtils() {
        SecretKeySpec secretKeySpec;
        Cipher cipher = null;
        try {
            secretKeySpec = new SecretKeySpec(new DESKeySpec(Base64.decode(ENCRYPTION_KEY_BASE64, 0)).getKey(), "DES");
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException unused) {
            secretKeySpec = null;
        }
        try {
            cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException unused2) {
            boolean z = Debug.DOLOGGING;
            this.mCipher = cipher;
            this.mKey = secretKeySpec;
            if (cipher != null) {
            }
            throw new NullPointerException("Cipher or key is null");
        }
        this.mCipher = cipher;
        this.mKey = secretKeySpec;
        if (cipher != null || secretKeySpec == null) {
            throw new NullPointerException("Cipher or key is null");
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0043 -> B:19:0x0044). Please submit an issue!!! */
    private String decrypt(String str) {
        byte[] bArr;
        String str2 = null;
        if (isEncrypted(str)) {
            String replace = str.replace(ENCRYPTION_PREFIX, GoogleAnalyticsConstants.EMPTY_LABEL);
            if (TextUtils.isEmpty(replace)) {
                return null;
            }
            try {
                bArr = Base64.decode(replace, 10);
            } catch (IllegalArgumentException unused) {
                boolean z = Debug.DOLOGGING;
                bArr = null;
            }
            if (bArr != null) {
                try {
                    synchronized (this.mCipher) {
                        try {
                            this.mCipher.init(2, this.mKey);
                            String str3 = new String(this.mCipher.doFinal(bArr), Charset.forName("UTF-8"));
                            try {
                                return str3;
                            } catch (Throwable th) {
                                th = th;
                                str2 = str3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                } catch (InvalidKeyException | BadPaddingException | IllegalBlockSizeException unused2) {
                    boolean z2 = Debug.DOLOGGING;
                    return str2;
                }
            }
            return null;
        }
        return null;
    }

    private String encrypt(String str) {
        String str2 = null;
        if (str != null) {
            byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
            try {
                synchronized (this.mCipher) {
                    this.mCipher.init(1, this.mKey);
                    byte[] doFinal = this.mCipher.doFinal(bytes);
                    str2 = ENCRYPTION_PREFIX + Base64.encodeToString(doFinal, 10);
                }
            } catch (InvalidKeyException | BadPaddingException | IllegalBlockSizeException unused) {
                boolean z = Debug.DOLOGGING;
            }
        }
        return str2;
    }

    public static EncryptionUtils getInstance() {
        return sInstance;
    }

    public String decryptIfNeeded(String str) {
        if (isEncrypted(str)) {
            str = decrypt(str);
        }
        boolean z = Debug.DOLOGGING;
        return str;
    }

    public String encryptIfNeeded(String str) {
        if (!isEncrypted(str)) {
            str = encrypt(str);
        }
        boolean z = Debug.DOLOGGING;
        return str;
    }

    public boolean isEncrypted(String str) {
        return str != null && str.startsWith(ENCRYPTION_PREFIX);
    }
}
