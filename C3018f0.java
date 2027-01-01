package io.adjoe.foundation;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.lz;
import defpackage.tm3;
import defpackage.zg0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;

/* JADX INFO: renamed from: io.adjoe.foundation.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3018f0 implements InterfaceC3012c0 {
    public final Context a;
    public final Lazy b;
    public volatile SecretKey c;
    public volatile Exception d;

    public C3018f0(Context context) {
        context.getClass();
        this.a = context;
        this.b = kotlin.a.b(C3016e0.a);
    }

    public final SecretKey a(File file) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file.getParentFile(), file.getName() + ".lock"), "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        SecretKeySpec secretKeySpecB = b(file);
                        if (secretKeySpecB != null) {
                            fileLockLock.release();
                            channel.close();
                            randomAccessFile.close();
                            return secretKeySpecB;
                        }
                        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                        keyGenerator.init(256);
                        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
                        secretKeyGenerateKey.getClass();
                        byte[] bArrA = a(secretKeyGenerateKey);
                        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
                        byte[] bArrEncode = Base64.encode(bArrA, 2);
                        bArrEncode.getClass();
                        tm3.f(file2, bArrEncode);
                        if (!file2.renameTo(file)) {
                            file.delete();
                            file2.renameTo(file);
                        }
                        fileLockLock.release();
                        channel.close();
                        randomAccessFile.close();
                        return secretKeyGenerateKey;
                    } catch (Throwable th) {
                        fileLockLock.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        l8c.b(channel, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    l8c.b(randomAccessFile, th4);
                    throw th5;
                }
            }
        } catch (Exception unused) {
            SecretKeySpec secretKeySpecB2 = b(file);
            if (secretKeySpecB2 != null) {
                return secretKeySpecB2;
            }
            KeyGenerator keyGenerator2 = KeyGenerator.getInstance("AES");
            keyGenerator2.init(256);
            SecretKey secretKeyGenerateKey2 = keyGenerator2.generateKey();
            secretKeyGenerateKey2.getClass();
            byte[] bArrA2 = a(secretKeyGenerateKey2);
            File file3 = new File(file.getParentFile(), file.getName() + ".tmp");
            byte[] bArrEncode2 = Base64.encode(bArrA2, 2);
            bArrEncode2.getClass();
            tm3.f(file3, bArrEncode2);
            if (!file3.renameTo(file)) {
                file.delete();
                file3.renameTo(file);
            }
            return secretKeyGenerateKey2;
        }
    }

    public final SecretKeySpec b(File file) {
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(tm3.d(file), 2);
            bArrDecode.getClass();
            return a(bArrDecode);
        } catch (Exception unused) {
            file.delete();
            try {
                Object value = this.b.getValue();
                value.getClass();
                ((KeyStore) value).deleteEntry("adjoe_log_wrapping_key");
            } catch (Exception unused2) {
            }
            return null;
        }
    }

    public final byte[] a(SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKeyGenerateKey;
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Object value = this.b.getValue();
        value.getClass();
        KeyStore.Entry entry = ((KeyStore) value).getEntry("adjoe_log_wrapping_key", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            secretKeyGenerateKey = secretKeyEntry.getSecretKey();
            secretKeyGenerateKey.getClass();
        } else {
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("adjoe_log_wrapping_key", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
            keyGenParameterSpecBuild.getClass();
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(keyGenParameterSpecBuild);
            secretKeyGenerateKey = keyGenerator.generateKey();
            secretKeyGenerateKey.getClass();
        }
        cipher.init(1, secretKeyGenerateKey);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(secretKey.getEncoded());
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        return bArr;
    }

    public final SecretKeySpec a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        if (bArr.length > 12) {
            byte[] bArrJ = lz.j(0, 12, bArr);
            byte[] bArrJ2 = lz.j(12, bArr.length, bArr);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            Object value = this.b.getValue();
            value.getClass();
            KeyStore.Entry entry = ((KeyStore) value).getEntry("adjoe_log_wrapping_key", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
            if (secretKey != null) {
                cipher.init(2, secretKey, new GCMParameterSpec(128, bArrJ));
                return new SecretKeySpec(cipher.doFinal(bArrJ2), "AES");
            }
            j2b.h("wrapping key missing for alias adjoe_log_wrapping_key");
            return null;
        }
        zg0.p("");
        return null;
    }

    @Override // io.adjoe.foundation.InterfaceC3012c0
    public final SecretKey a() {
        SecretKey secretKey = this.c;
        if (secretKey != null) {
            return secretKey;
        }
        Exception exc = this.d;
        if (exc == null) {
            synchronized (this) {
                SecretKey secretKey2 = this.c;
                if (secretKey2 != null) {
                    return secretKey2;
                }
                Exception exc2 = this.d;
                if (exc2 == null) {
                    try {
                        SecretKey secretKeyA = a(new File(this.a.getNoBackupFilesDir(), "adjoe_log_key_wrapped.bin"));
                        this.c = secretKeyA;
                        return secretKeyA;
                    } catch (Exception e) {
                        this.d = e;
                        throw new IllegalStateException("AndroidKeyStore log wrapping key is unavailable", e);
                    }
                }
                throw new IllegalStateException("AndroidKeyStore log wrapping key is unavailable", exc2);
            }
        }
        l2c.q("AndroidKeyStore log wrapping key is unavailable", exc);
        return null;
    }
}
