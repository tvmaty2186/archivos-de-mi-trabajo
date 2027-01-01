package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2531rC implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass78 A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{62, 56, 46, 57, 20, 41, 62, 45, 45, 46, 57, 46, 47, 20, 40, 39, 34, 40, 32, 20, 42, 45, Utf8.REPLACEMENT_BYTE, 46, 57, 20, 47, 46, 39, 42, 50};
    }

    public RunnableC2531rC(AnonymousClass78 anonymousClass78) {
        this.A00 = anonymousClass78;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A0K(A00(0, 31, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
