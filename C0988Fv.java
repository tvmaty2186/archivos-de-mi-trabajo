package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0988Fv implements InterfaceC2672tT {
    public static byte[] A01;
    public final /* synthetic */ C0986Ft A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-62, -64, -78, -65, -84, -81, -62, -77, -77, -78, -65, -78, -79, -84, -80, -71, -74, -80, -72, -84, -74, -82, -81, -84, -78, -59, -63, -78, -65, -69, -82, -71, -84, -69, -82, -61, -74, -76, -82, -63, -74, -68, -69};
    }

    public C0988Fv(C0986Ft c0986Ft) {
        this.A00 = c0986Ft;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2672tT
    public final void AEP() {
        this.A00.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2672tT
    public final void AG4() {
        this.A00.A0K(A00(0, 43, 50));
    }
}
