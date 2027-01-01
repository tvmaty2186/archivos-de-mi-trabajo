package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1008Gp implements InterfaceC1596bq {
    public static byte[] A01;
    public final /* synthetic */ C2164lA A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{109, 79, 64, 9, 90, 14, 74, 71, 93, 94, 79, 90, 77, 70, 14, 77, 65, 91, 64, 90, 75, 92, 93, 0, 6, 43, 49, 50, 35, 54, 33, 42, 39, 38, 98, 33, 45, 55, 44, 54, 39, 48, 49, 108, 98, 16, 39, 49, 50, 45, 44, 49, 39, 120, 98};
    }

    public C1008Gp(C2164lA c2164lA) {
        this.A00 = c2164lA;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1596bq
    public final void AES(InterfaceC1602bw interfaceC1602bw) {
        if (this.A00.A05().AB6() && interfaceC1602bw != null) {
            String str = A00(24, 31, 34) + interfaceC1602bw.A7d();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1596bq
    public final void AEs(Exception exc) {
        if (this.A00.A05().AB6()) {
            Log.e(C2304nR.A00(), A00(0, 24, 78), exc);
        }
    }
}
