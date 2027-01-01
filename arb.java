package defpackage;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class arb {
    public static boolean a = false;
    public static final byte[] b = a("RIFF");
    public static final byte[] c = a("WEBP");
    public static final byte[] d = a("VP8 ");
    public static final byte[] e = a("VP8L");
    public static final byte[] f = a("VP8X");

    public static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e2) {
            x7c.o("ASCII not found!", e2);
            return null;
        }
    }

    public static boolean b(int i2, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length + i2 <= bArr.length) {
            for (int i3 = 0; i3 < bArr2.length; i3++) {
                if (bArr[i3 + i2] == bArr2[i3]) {
                }
            }
            return true;
        }
        return false;
    }
}
