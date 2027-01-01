package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0996Gd extends AbstractC1778eo {
    public static byte[] A01;
    public final /* synthetic */ GT A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, 42, 61, 50, Utf8.REPLACEMENT_BYTE, 46, -23, 42, 45, 60, -23, 54, 42, 55, 42, 48, 46, 59, -23, 61, 49, 46, 50, 59, -23, 56, 64, 55, -23, 50, 54, 57, 59, 46, 60, 60, 50, 56, 55, 60, -9};
    }

    public C0996Gd(GT gt) {
        this.A00 = gt;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0B(C1125Lh c1125Lh) {
        this.A00.A1d(c1125Lh);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0C() {
        if (this.A00.A0J != null) {
            this.A00.A0J.ADi();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0F(InterfaceC1777en interfaceC1777en) {
        if (this.A00.A0C != null) {
            this.A00.A0C.A0L();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0G(C2331nt c2331nt) {
        this.A00.A16().A0F().A3j(C2485qS.A01(this.A00.A00), c2331nt.A03().getErrorCode(), c2331nt.A04());
        if (this.A00.A0J != null) {
            this.A00.A0J.AEr(c2331nt);
        }
    }
}
