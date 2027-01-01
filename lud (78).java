package com.bytedance.sdk.component.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.j2b;
import defpackage.kd4;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    private static final char[] ycx = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String ycx(File file) {
        FileInputStream fileInputStream;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            if (messageDigest == null) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr, 0, 8192);
                    if (i2 <= 0) {
                        String strYcx = ycx(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strYcx;
                        } catch (Exception e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 82);
                            return strYcx;
                        }
                    }
                    messageDigest.update(bArr, 0, i2);
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 76);
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (Exception e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 82);
                }
            }
        }
    }

    public static String ycx(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            if (i2 >= 0 && i2 + i3 <= bArr.length) {
                int i4 = i3 * 2;
                char[] cArr = new char[i4];
                int i5 = 0;
                for (int i6 = 0; i6 < i3; i6++) {
                    byte b = bArr[i6 + i2];
                    int i7 = i5 + 1;
                    char[] cArr2 = ycx;
                    cArr[i5] = cArr2[(b & 255) >> 4];
                    i5 += 2;
                    cArr[i7] = cArr2[b & 15];
                }
                return new String(cArr, 0, i4);
            }
            kd4.l();
            return null;
        }
        j2b.o("bytes is null");
        return null;
    }

    public static String ycx(byte[] bArr) {
        if (bArr != null) {
            return ycx(bArr, 0, bArr.length);
        }
        j2b.o("bytes is null");
        return null;
    }

    public static String ycx(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                    messageDigest.update(str.getBytes(C.UTF8_NAME));
                    return ycx(messageDigest.digest());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "f+cqkBCoXNOJRsQ=", "Vup4vQak", 99);
            }
        }
        return null;
    }
}
