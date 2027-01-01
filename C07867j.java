package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07867j extends LA {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-123, -124, -111, -111, -120, -107};
    }

    public C07867j(List<C1804fE> list) {
        super(list);
    }

    public static C07867j A00(JSONObject jSONObject, C1027Hi c1027Hi) {
        C07867j c07867j = new C07867j(LA.A07(jSONObject, c1027Hi, new L0()));
        c07867j.A3B(jSONObject);
        c07867j.A23(A01(0, 6, 27));
        return c07867j;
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
