package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1128Lk implements InterfaceC2147kr {
    public static byte[] A04;
    public final /* synthetic */ InterfaceC1785ev A00;
    public final /* synthetic */ C07937q A01;
    public final /* synthetic */ C7D A02;
    public final /* synthetic */ C2550rV A03;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{57, 30, 22, 19, 26, 27, 95, 11, 16, 95, 27, 16, 8, 17, 19, 16, 30, 27, 95, 30, 95, 18, 26, 27, 22, 30, 81};
    }

    public C1128Lk(C07937q c07937q, C2550rV c2550rV, InterfaceC1785ev interfaceC1785ev, C7D c7d) {
        this.A01 = c07937q;
        this.A03 = c2550rV;
        this.A00 = interfaceC1785ev;
        this.A02 = c7d;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2147kr
    public final void AEJ() {
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, 110);
        this.A02.A0F().A3j(C2485qS.A01(this.A01.A00), adErrorType.getErrorCode(), strA00);
        this.A00.AFQ(this.A01, C2331nt.A01(adErrorType, strA00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2147kr
    public final void AEU() {
        this.A03.A0J();
        this.A00.AE9(this.A01, this.A03);
        this.A02.A0F().A4p(this.A01.A01 != null);
    }
}
