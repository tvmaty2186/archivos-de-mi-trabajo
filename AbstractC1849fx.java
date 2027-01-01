package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1849fx {
    public static byte[] A00;
    public static String[] A01 = {"SZD1gnuwYC0ZDT5XCpN5wGg04vpvlXtv", "38Pkme0hctlwOycqXgIFmSt4EwGMsPu", "PZ5YSJhnqoOlFoXIJ", "MKZOkal4amZt32sY0duMnYWyMVrdvNv7", "PmMqC", "MtvBWYcgrX5nN2Ecp9gb0xGXALHF8kJ8", "836OSMulKGxVhnpon", "Ud77gBKi5ZcurXFgX0oEk2YfAMQgAhDP"};

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{25, 95, 67, 90, 91, 103, 96, 122, 107, 124, 125, 122, 103, 122, 103, 111, 98, 3, 20, 6, 16, 3, 21, 20, 21, 46, 7, 24, 21, 20, 30};
    }

    static {
        A01();
    }

    public static void A02(C1027Hi c1027Hi, C2155kz c2155kz, C07837g c07837g) {
        c2155kz.A0d(new C2153kx(c07837g.A35().A01(), C2398p0.A04, C2398p0.A04, c07837g.A1r(), A00(17, 14, 99)));
        boolean zA2Q = c07837g.A2Q();
        String strA00 = A00(17, 14, 99);
        if (zA2Q) {
            C2151kv c2151kv = new C2151kv(c07837g.A1Y(), c07837g.A1r(), strA00);
            c2151kv.A04 = true;
            c2151kv.A03 = A00(0, 5, 37);
            c2155kz.A0Y(c2151kv);
        }
        boolean zA33 = C2272mv.A33(c1027Hi, C1645cd.A03());
        String strA09 = c07837g.A32().A0I().A09();
        if (!TextUtils.isEmpty(strA09)) {
            C2151kv c2151kv2 = new C2151kv(strA09, c07837g.A1r(), A00(17, 14, 99), c07837g.A32().A0I().A06());
            if (zA2Q && !zA33) {
                c2155kz.A0Y(c2151kv2);
            } else {
                c2155kz.A0b(c2151kv2);
            }
        }
        String strA08 = c07837g.A32().A0I().A08();
        if (strA08 != null) {
            c2155kz.A0d(new C2153kx(strA08, AbstractC1844fs.A00(c07837g.A32().A0I()), AbstractC1844fs.A01(c07837g.A32().A0I()), c07837g.A1r(), A00(17, 14, 99)));
        }
        AbstractC1843fr.A00(c07837g, c2155kz, strA00);
        Iterator<String> it = c07837g.A32().A0L().A03().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[3].charAt(13) == 'A') {
                throw new RuntimeException();
            }
            A01[5] = "OaJBMb3uVjEUmdwMqKaIaowf8It3Pi62";
            if (zHasNext) {
                c2155kz.A0d(new C2153kx(it.next(), -1, -1, c07837g.A1r(), A00(17, 14, 99)));
            } else {
                Iterator<C2021io> it2 = c07837g.A1w().iterator();
                while (isDSL) {
                    c2155kz.A0d(new C2153kx(it2.next().A02(), -1, -1, c07837g.A1r(), A00(17, 14, 99)));
                }
                Iterator<C2347oA> it3 = c07837g.A1v().iterator();
                while (isDSL) {
                    c2155kz.A0d(new C2153kx(it3.next().A02(), -1, -1, c07837g.A1r(), A00(17, 14, 99)));
                }
                return;
            }
        }
    }

    public static void A03(C1027Hi c1027Hi, C2155kz c2155kz, C07837g c07837g) {
        int i2 = 0;
        for (C1804fE c1804fE : c07837g.A39()) {
            String strA08 = c1804fE.A0I().A08();
            if (strA08 != null) {
                C2153kx c2153kx = new C2153kx(strA08, AbstractC1844fs.A00(c1804fE.A0I()), AbstractC1844fs.A01(c1804fE.A0I()), c07837g.A1r(), A00(5, 12, 28));
                if (i2 == 0) {
                    c2155kz.A0c(c2153kx);
                } else {
                    c2155kz.A0d(c2153kx);
                }
            }
            String[] strArr = A01;
            if (strArr[2].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[0] = "d4OGgqInyGax2uUwuJ6rocUy9OK0g6RJ";
            strArr2[7] = "8ZRzgNChvbJeQD0ONiajCC1PQNrhJWUQ";
            AbstractC1843fr.A00(c07837g, c2155kz, A00(17, 14, 99));
            Iterator<String> it = c1804fE.A0L().A03().iterator();
            while (it.hasNext()) {
                c2155kz.A0d(new C2153kx(it.next(), -1, -1, c07837g.A1r(), A00(5, 12, 28)));
            }
            if (!TextUtils.isEmpty(c1804fE.A0I().A09())) {
                new C2151kv(c1804fE.A0I().A09(), c07837g.A1r(), A00(5, 12, 28), c1804fE.A0I().A06()).A04 = false;
            }
            i2++;
        }
    }
}
