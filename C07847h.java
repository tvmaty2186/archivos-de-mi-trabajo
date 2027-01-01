package com.facebook.ads.redexgen.X;

import com.newleaf.app.android.victor.config.ExtrasKt;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07847h extends LA {
    public static byte[] A00 = null;
    public static String[] A01 = {"jMc", "F9KJU5nWCxEJfH1MtrJPQ98rlg2xhqhb", "7jNlYgKw34wypv3TsOCVRM97qni1IFkS", "W5gvHzH3tQhCbbf1Q7sr07NWbFeRHxz0", "QDsxhdyObZs2LD8uuSUlwesP8VUImdt4", "RqkZZA1TQwwc7Sj8gFRGBwQRvCLKOG1p", ExtrasKt.KISS_TYPE_COMIC_STR, "FXFS7BhAGvbRYPXLgdilxhgSLH2Ol13Z"};
    public static final long serialVersionUID = 5751287062553772012L;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[0].length() == 16) {
                throw new RuntimeException();
            }
            A01[0] = "basKOcZiobbMvO07tra14WeVIAzrAzDF";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 105);
            i5++;
        }
    }

    public static void A02() {
        A00 = new byte[]{5, -8, 11, 0, 13, -4};
    }

    static {
        A02();
    }

    public C07847h(List<C1804fE> list) {
        super(list);
    }

    public static C07847h A00(JSONObject jSONObject, C1027Hi c1027Hi) {
        C07847h c07847h = new C07847h(LA.A07(jSONObject, c1027Hi, new C1115Kx()));
        c07847h.A3B(jSONObject);
        c07847h.A23(A01(0, 6, 46));
        return c07847h;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1803fD
    public final int A1L() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1803fD
    public final int A1M() {
        return 0;
    }
}
