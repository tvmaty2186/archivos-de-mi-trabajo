package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1889gb {
    public static C1888ga A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{58, 54, 52, 119, Utf8.REPLACEMENT_BYTE, 56, 58, 60, 59, 54, 54, 50, 119, 56, 61, 42, 119, 24, 29, 6, 11, 28, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C1888ga A00(C1026Hh c1026Hh) {
        if (A00 == null) {
            synchronized (C1888ga.class) {
                if (A00 == null) {
                    A00 = new C1888ga(new JV(c1026Hh.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE), c1026Hh), 0)));
                }
            }
        }
        return A00;
    }
}
