package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2052jJ {
    public static String[] A02 = {"m3GQXqMIPLmV90", "GJHyDe1taa8sHfj0RdGpKE", "t", "zKiEjVGqR6UxWk3mC7l5flqkwPkxbPZ9", "lYl1u7brtSi69pWajNdkV6Hph567Zy88", "N", "zHwy1NdKzCctMJy4ad", "VUD"};
    public C2049jG A00 = new C2049jG();
    public final InterfaceC2050jH A01;

    public C2052jJ(InterfaceC2050jH interfaceC2050jH) {
        this.A01 = interfaceC2050jH;
    }

    public final View A00(int i2, int i3, int i4, int i5) {
        int iA9K = this.A01.A9K();
        int next = this.A01.A9J();
        int childEnd = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View viewA7s = this.A01.A7s(i2);
            int iA7v = this.A01.A7v(viewA7s);
            int i6 = this.A01.A7u(viewA7s);
            this.A00.A03(iA9K, next, iA7v, i6);
            if (i4 != 0) {
                this.A00.A01();
                this.A00.A02(i4);
                if (this.A00.A04()) {
                    return viewA7s;
                }
            }
            if (i5 != 0) {
                this.A00.A01();
                this.A00.A02(i5);
                if (this.A00.A04()) {
                    view = viewA7s;
                }
            }
            i2 += childEnd;
        }
        return view;
    }

    public final boolean A01(View view, int i2) {
        this.A00.A03(this.A01.A9K(), this.A01.A9J(), this.A01.A7v(view), this.A01.A7u(view));
        if (i2 != 0) {
            this.A00.A01();
            this.A00.A02(i2);
            C2049jG c2049jG = this.A00;
            String[] strArr = A02;
            if (strArr[2].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[4] = "CcDsiz54oXOGEpv23ROy12CWsbWYVe77";
            strArr2[3] = "dAE2WpjUb7j7qwunRRlMht4isYwoMM8P";
            return c2049jG.A04();
        }
        return false;
    }
}
