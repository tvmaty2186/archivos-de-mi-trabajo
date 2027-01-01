package io.adjoe.foundation;

import android.util.Base64;
import defpackage.lz;
import defpackage.zg0;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.adjoe.foundation.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3051w0 {
    public final InterfaceC3012c0 a;

    public C3051w0(InterfaceC3012c0 interfaceC3012c0) {
        interfaceC3012c0.getClass();
        this.a = interfaceC3012c0;
    }

    public final String a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        str.getClass();
        SecretKey secretKeyA = this.a.a();
        byte[] bArrDecode = Base64.decode(str, 2);
        if (bArrDecode.length <= 12) {
            zg0.p("");
            return null;
        }
        byte[] bArrJ = lz.j(0, 12, bArrDecode);
        byte[] bArrJ2 = lz.j(12, bArrDecode.length, bArrDecode);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeyA, new GCMParameterSpec(128, bArrJ));
        byte[] bArrDoFinal = cipher.doFinal(bArrJ2);
        bArrDoFinal.getClass();
        return new String(bArrDoFinal, Charsets.UTF_8);
    }

    public final String b(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        SecretKey secretKeyA = this.a.a();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeyA);
        byte[] iv = cipher.getIV();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }
}
