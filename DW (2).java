package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class DW extends AbstractRunnableC2388oq {
    public static byte[] A02;
    public final /* synthetic */ C6C A00;
    public final /* synthetic */ C5V A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{88, 111, 124, 124, 127, 104, 115, 116, 125, 58, 115, 116, 126, 127, 124, 115, 116, 115, 110, 127, 118, 99};
    }

    public DW(C6C c6c, C5V c5v) {
        this.A00 = c6c;
        this.A01 = c5v;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (this.A00.A0X.getState() == EnumC1618cC.A02 && this.A00.A0X.getCurrentPositionInMillis() == A00()) {
            this.A00.A0W(A00(0, 22, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        }
    }
}
