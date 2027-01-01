package com.bytedance.sdk.openadsdk.utils;

import com.applovin.shadow.okio.Utf8;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class tru {
    private static final ThreadLocal<SecureRandom> ycx = new ThreadLocal<>();

    public static String ycx() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = ycx;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & Utf8.REPLACEMENT_BYTE);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long j = 0;
        long j2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j2 = (j2 << 8) | ((long) (bArr[i2] & 255));
        }
        for (int i3 = 8; i3 < 16; i3++) {
            j = (j << 8) | ((long) (bArr[i3] & 255));
        }
        return new UUID(j2, j).toString();
    }
}
