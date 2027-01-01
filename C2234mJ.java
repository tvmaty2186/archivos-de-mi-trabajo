package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2234mJ {
    public static C2234mJ A00 = new C2234mJ();

    public static C2234mJ A00() {
        return A00;
    }

    public final HD A01(C2164lA c2164lA, boolean z) {
        return new HD(c2164lA, z, new C2145kp());
    }

    public final Map<String, String> A02(C2164lA c2164lA) {
        try {
            return A01(c2164lA, false).A06();
        } catch (Throwable th) {
            c2164lA.A08().A4j(th);
            return C2226mB.A01(c2164lA);
        }
    }
}
