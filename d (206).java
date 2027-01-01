package com.bykv.vk.openvk.preload.geckox.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import defpackage.do3;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.my5;
import defpackage.x7c;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private static char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a(InputStream inputStream, String str) throws Exception {
        if (str == null) {
            my5.h("md5 check failed: md5 == null");
            return;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            try {
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i2 = inputStream.read(bArr, 0, 4096);
                        if (i2 == -1) {
                            break;
                        } else {
                            messageDigest.update(bArr, 0, i2);
                        }
                        CloseableUtils.close(inputStream);
                        throw th;
                    }
                    CloseableUtils.close(inputStream);
                    try {
                        byte[] bArrDigest = messageDigest.digest();
                        String strA = a(bArrDigest, bArrDigest.length);
                        if (str.equals(strA)) {
                            return;
                        }
                        my5.h(do3.j("md5 check failed file: local md5:", strA, " expect md5:", str));
                    } catch (Exception e) {
                        x7c.o(do3.g(e, new StringBuilder("md5 check failed:")), e);
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("md5 check failed:" + e2.getMessage(), e2);
                }
            } catch (Throwable th) {
                CloseableUtils.close(inputStream);
                throw th;
            }
        } catch (Exception e3) {
            x7c.o(do3.g(e3, new StringBuilder("md5 check failed:")), e3);
        }
    }

    private static String a(byte[] bArr, int i2) {
        if (bArr != null) {
            if (i2 <= bArr.length) {
                int i3 = i2 << 1;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    byte b = bArr[i5];
                    int i6 = i4 + 1;
                    char[] cArr2 = a;
                    cArr[i4] = cArr2[(b & 255) >> 4];
                    i4 += 2;
                    cArr[i6] = cArr2[b & 15];
                }
                return new String(cArr, 0, i3);
            }
            kd4.l();
            return null;
        }
        j2b.o("bytes is null");
        return null;
    }
}
