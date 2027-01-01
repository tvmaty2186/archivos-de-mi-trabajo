package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2755uo {
    public static String[] A00 = {"zHQaRI8Z04iZfuq60cOZ3MtOUQtnyLXk", "Py81lTfXTPvOohagzwztlFMwKgIeaa04", "ZBx", "ff4Sljy7OS0rEQC0yVPpTgSrr8dBXGgO", "WJ7E7dTZMlxiqC9ofw7stZL7dYzOgEyn", "lEp0yqe8iFuZgqtiF5MEL7dQIxoaDf7o", "1LQBU", "K3MGC9Pem9CSlPJADsZARPOkTW1wXgVW"};

    public static AbstractC2754un A00(C2758ur c2758ur, Bundle bundle, boolean z) {
        AbstractC2754un c0942Ea;
        c2758ur.A06().A0H().A00(false);
        C1804fE c1804fEA32 = c2758ur.A05().A32();
        double dA00 = AbstractC2744ud.A00(c1804fEA32);
        boolean zA0U = c2758ur.A05().A32().A0U();
        boolean zA06 = AbstractC2744ud.A06(c2758ur.A00(), c2758ur.A01(), dA00);
        AbstractC1770ef abstractC1770efA00 = C1771eg.A00(c2758ur.A06(), c2758ur.A07(), "", AbstractC2420pP.A00(c2758ur.A05().A32().A0K().A06()), new HashMap(), c2758ur.A05().A33());
        boolean z2 = !TextUtils.isEmpty(c1804fEA32.A0I().A09());
        if (C2272mv.A1z(c2758ur.A06())) {
            c2758ur.A06().A0B().AM7(c2758ur.A02(), c2758ur.A05().A37(), z2);
        }
        if (zA0U && (abstractC1770efA00 instanceof C07977u)) {
            boolean zA01 = A01(c2758ur);
            if (A00[2].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[5] = "IYiemLW0pAZJelR9U10I0UE8BphOsSCr";
            strArr[3] = "HZnaFTaa8UnZev8t8IWfBJ4wHjAxjheL";
            c0942Ea = zA01 ? new EE(c2758ur) : new ET(c2758ur);
        } else if (z2) {
            c0942Ea = new C07566f(c2758ur);
        } else {
            if (c2758ur.A05().A2M()) {
                return new C0948Eg(c2758ur);
            }
            if (c2758ur.A05().A2V()) {
                c0942Ea = new C07586h(c2758ur);
            } else if (C2272mv.A2l(c2758ur.A06())) {
                c0942Ea = new C07576g(c2758ur, zA06);
            } else if (zA06) {
                c0942Ea = new C0946Ee(c2758ur, c2758ur.A00() == 2);
            } else {
                c0942Ea = new C0942Ea(c2758ur, AbstractC2744ud.A04(dA00));
            }
        }
        if (z) {
            c0942Ea.A1X(c1804fEA32, c2758ur.A05().A37(), dA00, bundle);
        }
        return c0942Ea;
    }

    public static boolean A01(C2758ur c2758ur) {
        return c2758ur.A05().A2q() || c2758ur.A05().A2M() || c2758ur.A05().A2K();
    }
}
