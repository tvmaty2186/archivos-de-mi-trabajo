package io.adjoe.foundation;

import android.util.Base64;
import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.adjoe.foundation.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3022h0 {
    public final SDKLoggingRemoteConfigProvider a;
    public PublicKey b;
    public Integer c;

    public C3022h0(SDKLoggingRemoteConfigProvider sDKLoggingRemoteConfigProvider) {
        sDKLoggingRemoteConfigProvider.getClass();
        this.a = sDKLoggingRemoteConfigProvider;
    }

    public final C3049v0 a(byte[] bArr) {
        Integer num;
        bArr.getClass();
        String logsPublicKey = this.a.getLogsPublicKey();
        if (logsPublicKey == null || StringsKt.V(logsPublicKey)) {
            throw C3026j0.a;
        }
        int iHashCode = logsPublicKey.hashCode();
        PublicKey publicKeyGeneratePublic = this.b;
        if (publicKeyGeneratePublic == null || (num = this.c) == null || iHashCode != num.intValue()) {
            try {
                try {
                    publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(new Regex("\\s+").replace(kotlin.text.d.u(kotlin.text.d.u(kotlin.text.d.u(kotlin.text.d.u(logsPublicKey, "-----BEGIN PUBLIC KEY-----", "", false), "-----END PUBLIC KEY-----", "", false), "-----BEGIN RSA PUBLIC KEY-----", "", false), "-----END RSA PUBLIC KEY-----", "", false), ""), 0)));
                    publicKeyGeneratePublic.getClass();
                    this.b = publicKeyGeneratePublic;
                    this.c = Integer.valueOf(iHashCode);
                } catch (Exception unused) {
                    throw C3024i0.a;
                }
            } catch (Exception unused2) {
                throw C3024i0.a;
            }
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeyGenerateKey);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        iv.getClass();
        bArrDoFinal.getClass();
        int length = iv.length;
        int length2 = bArrDoFinal.length;
        byte[] bArrCopyOf = Arrays.copyOf(iv, length + length2);
        System.arraycopy(bArrDoFinal, 0, bArrCopyOf, length, length2);
        Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher2.init(1, publicKeyGeneratePublic);
        byte[] bArrDoFinal2 = cipher2.doFinal(secretKeyGenerateKey.getEncoded());
        bArrDoFinal2.getClass();
        int length3 = bArrDoFinal2.length;
        int length4 = bArrCopyOf.length;
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrDoFinal2, length3 + length4);
        System.arraycopy(bArrCopyOf, 0, bArrCopyOf2, length3, length4);
        return new C3049v0(bArrCopyOf2);
    }
}
