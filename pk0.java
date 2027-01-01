package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class pk0 {
    public static final char[] a;

    static {
        char[] cArr = new char[512];
        for (int i2 = 0; i2 < 256; i2++) {
            cArr[i2] = "0123456789abcdef".charAt(i2 >>> 4);
            cArr[i2 | 256] = "0123456789abcdef".charAt(i2 & 15);
        }
        a = cArr;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i3 = 0; i3 < 16; i3++) {
            bArr["0123456789abcdef".charAt(i3)] = (byte) i3;
        }
    }

    public static void a(byte b, char[] cArr, int i2) {
        int i3 = b & 255;
        char[] cArr2 = a;
        cArr[i2] = cArr2[i3];
        cArr[i2 + 1] = cArr2[i3 | 256];
    }

    public static void b(char[] cArr, int i2) {
        a((byte) 0, cArr, i2);
        a((byte) 0, cArr, i2 + 2);
        a((byte) 0, cArr, i2 + 4);
        a((byte) 0, cArr, i2 + 6);
        a((byte) 0, cArr, i2 + 8);
        a((byte) 0, cArr, i2 + 10);
        a((byte) 0, cArr, i2 + 12);
        a((byte) 0, cArr, i2 + 14);
    }
}
