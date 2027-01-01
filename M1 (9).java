package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class M1 {
    public static final Map<String, WeakReference<C1314Tb>> A00 = new HashMap();

    public static int A00() {
        return A00.size();
    }

    public static C1314Tb A01(C1027Hi c1027Hi, LA la, int i2, YJ yj) {
        C1314Tb c1314Tb = new C1314Tb(c1027Hi, la, c1027Hi.A02().A0A(), i2);
        c1314Tb.A0h(yj);
        c1314Tb.A0a();
        A00.put(la.A1r(), new WeakReference<>(c1314Tb));
        return c1314Tb;
    }

    public static C1314Tb A02(String str) {
        WeakReference<C1314Tb> weakReference = A00.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(LA la, C1314Tb c1314Tb) {
        A00.put(la.A1r(), new WeakReference<>(c1314Tb));
    }

    public static void A04(String str) {
        A00.remove(str);
    }
}
