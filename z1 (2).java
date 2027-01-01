package io.adjoe.foundation;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.tm3;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z1 implements InterfaceC3012c0 {
    public final Context a;
    public final KeyStore b;
    public volatile SecretKey c;

    public z1(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        context.getClass();
        this.a = context;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        this.b = keyStore;
    }

    @Override // io.adjoe.foundation.InterfaceC3012c0
    public final SecretKey a() {
        SecretKey secretKeyGenerateKey;
        SecretKey secretKey = this.c;
        if (secretKey != null) {
            return secretKey;
        }
        synchronized (this) {
            try {
                SecretKey secretKey2 = this.c;
                if (secretKey2 != null) {
                    return secretKey2;
                }
                b();
                File file = new File(this.a.getFilesDir(), "adjoe_log_key.enc");
                if (file.exists()) {
                    byte[] bArrD = tm3.d(file);
                    KeyStore.Entry entry = this.b.getEntry("adjoe_log_rsa_wrapper", null);
                    entry.getClass();
                    PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(2, privateKey);
                    secretKeyGenerateKey = new SecretKeySpec(cipher.doFinal(bArrD), "AES");
                } else {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(256);
                    secretKeyGenerateKey = keyGenerator.generateKey();
                    secretKeyGenerateKey.getClass();
                    tm3.f(file, a(secretKeyGenerateKey));
                }
                this.c = secretKeyGenerateKey;
                return secretKeyGenerateKey;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (this.b.containsAlias("adjoe_log_rsa_wrapper")) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 25);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(this.a).setAlias("adjoe_log_rsa_wrapper").setSubject(new X500Principal("CN=adjoe_log_rsa_wrapper")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).setKeySize(VttCssStyle.STYLE_HAS_SHADOW_WIDTH).build();
        keyPairGeneratorSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    public final byte[] a(SecretKey secretKey) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKey = this.b.getCertificate("adjoe_log_rsa_wrapper").getPublicKey();
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(publicKey.getAlgorithm()).generatePublic(new X509EncodedKeySpec(publicKey.getEncoded()));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyGeneratePublic);
        byte[] bArrDoFinal = cipher.doFinal(secretKey.getEncoded());
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }
}
