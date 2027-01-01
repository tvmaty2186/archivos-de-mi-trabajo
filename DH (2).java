package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class DH implements InterfaceC2803va {
    public static byte[] A01;
    public final /* synthetic */ C07495y A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{49, 55, 33, 54, 27, 42, 37, 50, 45, 35, 37, 48, 45, 43, 42, 27, 45, 37, 38};
    }

    public DH(C07495y c07495y) {
        this.A00 = c07495y;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2803va
    public final void AEL() {
        this.A00.A0o.A00(this.A00.A0r);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2803va
    public final void AEM() {
        this.A00.A0o.A01(this.A00.A0r);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2803va
    public final void AG5() {
        this.A00.A0S = false;
        if (this.A00.A08 != null) {
            this.A00.A08.setProgress(100);
        }
        AbstractC2495qc.A0P(this.A00.A08, 8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2803va
    public final void AGE(String str) {
        this.A00.A0S = true;
        AbstractC2495qc.A0P(this.A00.A08, 0);
        if (this.A00.A07 != null) {
            this.A00.A07.setUrl(str);
        }
        if (!this.A00.A0P && this.A00.A02 > 1) {
            this.A00.A0P = true;
            this.A00.A12(A00(0, 19, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        }
        C07495y.A03(this.A00);
    }
}
