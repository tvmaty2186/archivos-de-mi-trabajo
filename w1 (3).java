package io.adjoe.core.net;

import defpackage.ez9;
import defpackage.v10;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class w1 {
    public static final String a(io.adjoe.sdk.a aVar, String str) throws NoSuchAlgorithmException {
        aVar.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
        string.getClass();
        String upperCase = ez9.K(8, StringsKt.Z(string, 32, '0')).toUpperCase();
        upperCase.getClass();
        sb.append(upperCase);
        sb.append('-');
        sb.append(aVar.getOrdinal());
        return sb.toString();
    }

    public static final String a(io.adjoe.sdk.a aVar, String str, Throwable th) {
        aVar.getClass();
        str.getClass();
        String message = aVar.getMessage();
        if (message != null && message.length() != 0) {
            return a(aVar, str) + ": " + aVar.getMessage();
        }
        if (th instanceof d1) {
            StringBuilder sb = new StringBuilder();
            sb.append(a(aVar, str));
            sb.append(": A server error occurred (HTTP ");
            return v10.g(sb, ((d1) th).a, ')');
        }
        return a(aVar, str);
    }
}
