package io.adjoe.protection.core;

import com.applovin.shadow.okio.Utf8;
import defpackage.zg0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p {
    public static final Pattern a = Pattern.compile("^[0-9a-f]{64}$");
    private static final byte[] b = {-10, -72, -36, -70, 112, 87, -71, -63, -86, -2, -65, -10, 4, 86, -32, -122, -98, 0, -71, -20, -100, -95, -30, 105, 79, 66, 18, -22, 118, -121, -10, 43, 64, 107, -60, -83, -84, 38, 78, -76, -115, Utf8.REPLACEMENT_BYTE, -2, 64, -58, 30, 117, -2, -6, -116, -55, 48, 91, 27, 62, -22, -1, 50, -108, 5, -98, 20, 10, -85, -35, 46, -87, -124, 73, 25, 55, -128, 85, 27, -109, -124, -55, 17, 33, 105, 95, 52, 55, 1, -22, -10, 109, -113, 127, -5, -116, 47, -86, 78, -1, -123, 108, 16, 70, 37, 111, -128, -54, 6, -84, 84, -105, 123, 97, 5, -95, 80, -7, -46, -16, -26, 108, -14, -102, -54, 22, -42, -38, -72, -121, -87, 5, 78, 77, -21, -19, 51, 36, 109, -128, 103, 100, -60, -89, 59, -30, -52, 80, -107, 76, 42, 65, 2, 86, -109, -4, -107, 17, 8, 11, 32, 82, 57, 29, Utf8.REPLACEMENT_BYTE, -27, 97, -120, -68, -30, 121, 84, -117, -32, 96, 30, -100, -9, -67, -79, -57, -115, 93, -66, -70, -127, 46, 83, 69, 126, -64, -16, -91, 9, 7, -116, 20, -123, -109, -46, -93, 92, -5, 105, -1, -100, -17, -98, 16, -107, -116, 16, -16, -16, 111, 22, 81, 46, 39, 76, -60, -116, -88, -66, 21, -28, -92, 87, 15, 71, -20, -118, 96, 110, 100, 112, 75, 117, 108, -99, 87, -81, -91, 82, 87, -11, -45, -121, 25, 68, 16, -48, -51, 54, -73, 99, 10, 95, -40, -15};
    private static MessageDigest c = null;

    public static String a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            zg0.p("encoded and salt need to have equal byte length");
            return null;
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] ^ bArr2[i2];
            byte[] bArr4 = b;
            bArr3[i2] = (byte) (i3 ^ bArr4[i2 % bArr4.length]);
        }
        return new String(bArr3, StandardCharsets.UTF_8);
    }

    public static byte[] a(String str) {
        if (c == null) {
            try {
                c = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException e) {
                e.toString();
                return new byte[0];
            }
        }
        byte[] bArrDigest = c.digest(str.getBytes(StandardCharsets.UTF_8));
        c.reset();
        return bArrDigest;
    }
}
