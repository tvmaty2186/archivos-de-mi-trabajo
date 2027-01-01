package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ea {
    private static final byte[] ycx = ycx("VP8X");

    public static boolean ycx(byte[] bArr, int i2) {
        try {
            boolean zYcx = ycx(bArr, i2 + 12, ycx);
            int i3 = i2 + 20;
            if (bArr.length <= i3) {
                return false;
            }
            return zYcx && ((bArr[i3] & 2) == 2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "cuMskgaQZsaEf8NUgAI=", "Uv0MmwqxaNOFTuBYjgGILVrqKIc=", 30);
            return false;
        }
    }

    private static byte[] ycx(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "cuMskgaQZsaEf8NUgAI=", "Wv0unAqecNOFWQ==", 14);
            return new byte[1];
        }
    }

    private static boolean ycx(byte[] bArr, int i2, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i2 > bArr.length) {
            return false;
        }
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            if (bArr[i3 + i2] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }
}
