package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1663cv {
    public static byte[] A02;
    public final List<VC> A00;
    public final ZP[] A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-2, 35, 43, 22, 33, 30, 25, -43, 24, 33, 36, 40, 26, 25, -43, 24, 22, 37, 41, 30, 36, 35, -43, 34, 30, 34, 26, -43, 41, 46, 37, 26, -43, 37, 39, 36, 43, 30, 25, 26, 25, -17, -43, -68, -53, -53, -57, -60, -66, -68, -49, -60, -54, -55, -118, -66, -64, -68, -120, -111, -117, -109, -50, -35, -35, -39, -42, -48, -50, -31, -42, -36, -37, -100, -48, -46, -50, -102, -92, -99, -91};
    }

    public C1663cv(List<VC> list) {
        this.A00 = list;
        this.A01 = new ZP[list.size()];
    }

    public final void A02(long j, C1153Mk c1153Mk) {
        AbstractC1446Yp.A03(j, c1153Mk, this.A01);
    }

    public final void A03(InterfaceC1453Yw interfaceC1453Yw, C1670d2 c1670d2) {
        for (int i2 = 0; i2 < i; i2++) {
            c1670d2.A05();
            ZP zpALm = interfaceC1453Yw.ALm(c1670d2.A03(), 3);
            VC vc = this.A00.get(i2);
            String str = vc.A0W;
            AbstractC1131Ln.A09(A00(43, 19, 17).equals(str) || A00(62, 19, 35).equals(str), A00(0, 43, 107) + str);
            C1098Ke c1098KeA11 = new C1098Ke().A0y(vc.A0T != null ? vc.A0T : c1670d2.A04()).A11(str);
            int i3 = vc.A0H;
            C1098Ke c1098KeA10 = c1098KeA11.A0n(i3).A10(vc.A0V);
            int i4 = vc.A03;
            zpALm.A7E(c1098KeA10.A0Z(i4).A12(vc.A0X).A14());
            this.A01[i2] = zpALm;
        }
    }
}
