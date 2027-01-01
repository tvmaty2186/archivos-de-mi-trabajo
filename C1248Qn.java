package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1248Qn extends Exception {
    public static byte[] A03;
    public final int A00;
    public final VC A01;
    public final boolean A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{125, 73, 88, 85, 83, 104, 78, 93, 95, 87, 28, 75, 78, 85, 72, 89, 28, 90, 93, 85, 80, 89, 88, 6, 28};
    }

    public C1248Qn(int i2, VC vc, boolean z) {
        super(A00(0, 25, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE) + i2);
        this.A02 = z;
        this.A00 = i2;
        this.A01 = vc;
    }
}
