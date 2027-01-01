package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class SB implements InterfaceC1179Nk {
    public static byte[] A00;
    public static final boolean A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{47, 40, 58, 44, 99, 100, 118, 111, 31, 51, Utf8.REPLACEMENT_BYTE, 36, 49, 48};
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    static {
        boolean z;
        A01();
        if (A00(8, 6, 8).equals(N1.A05)) {
            if (!A00(4, 4, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE).equals(N1.A06)) {
                if (!A00(0, 4, 56).equals(N1.A06)) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        A01 = z;
    }
}
