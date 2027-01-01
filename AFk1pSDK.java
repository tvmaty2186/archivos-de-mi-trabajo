package com.appsflyer.internal;

/* JADX INFO: loaded from: classes3.dex */
public class AFk1pSDK {
    public static void getRevenue(byte[] bArr, byte b, long j) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (((1 << i2) & j) != 0) {
                bArr[i2] = (byte) (bArr[i2] ^ b);
            }
        }
    }
}
