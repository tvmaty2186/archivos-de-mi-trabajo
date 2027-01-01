package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1848fw {
    public static byte[] A00;
    public static String[] A01 = {"kdNZsDbIr2FjUgQ6", "G4tbE8YXKkBHtbRzjHgF1iVs8BhQX3ki", "rgsd1nh14jUfY0oEDkCzVbJlkUwrdBXO", "6d8i19T6TQ9xRiUYh6SOmARBfT83lkdi", "2FsjHYpAfMpiihTdUse", "xtyrzkpFCSmXtl0pVvZtRxgukiiALNOU", "PnjWz3Ubzat8tEiN6RTB47L4MZQANY1H", "IONaBzwOxfylvpW8Ch"};

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[6].charAt(12) != strArr[5].charAt(12)) {
                break;
            }
            A01[2] = "wyIfRhN1EoOdsBbK5VRzuRP5Lc7uqmgb";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b = (byte) ((bArrCopyOfRange[i5] - i4) - 100);
            if (A01[0].length() == 15) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[3] = "fUzr4JaNgjTtoWHz8k6HkVts9HpSP1Qi";
            strArr2[1] = "zuQx1GaumRIGoFj6MrcQJkCLkICnzrhi";
            bArrCopyOfRange[i5] = b;
            i5++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-88, -30, -18, -25, -26, -31, -26, -20, -35, -22, -21, -20, -31, -20, -31, -39, -28};
    }

    static {
        A01();
    }

    public static void A02(C1027Hi c1027Hi, LA la, boolean z, InterfaceC1846fu interfaceC1846fu) {
        if (!C2272mv.A2E(c1027Hi)) {
            C2155kz c2155kz = new C2155kz(c1027Hi);
            C1827fb c1827fbA07 = la.A32().A0I().A07();
            c2155kz.A0e(new C2301nO(la.A37(), c1027Hi.A0A()));
            if (c1827fbA07 == null) {
                interfaceC1846fu.AGK(AdError.CACHE_ERROR);
                return;
            }
            if (c1827fbA07.A0d()) {
                interfaceC1846fu.AGL();
                if (A01[2].charAt(7) != '1') {
                    throw new RuntimeException();
                }
                A01[0] = "84TqyqDRqUmJCVM8";
                return;
            }
            C2151kv c2151kv = new C2151kv(c1827fbA07.A0M(), la.A1r(), la.A1c());
            c2151kv.A04 = true;
            c2151kv.A03 = A00(0, 5, 22);
            switch (C1845ft.A00[c1827fbA07.A0G().ordinal()]) {
                case 1:
                case 2:
                    c2155kz.A0Y(c2151kv);
                    break;
            }
            c2155kz.A0c(new C2153kx(la.A35().A01(), -1, -1, la.A1r(), la.A1c()));
            c2155kz.A0c(new C2153kx(c1827fbA07.A0L(), -1, -1, la.A1r(), la.A1c()));
            AbstractC1843fr.A00(la, c2155kz, A00(5, 12, 20));
            c2155kz.A0X(new KS(c1027Hi, interfaceC1846fu, c2155kz, c1827fbA07, z), new C2148ks(la.A1r(), la.A1c()));
            return;
        }
        interfaceC1846fu.AGL();
    }
}
