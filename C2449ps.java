package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2449ps {
    public static String[] A05 = {"W6VRHda5gtLUaPITsfC2cAClSG72uAjU", "InoKloHDgq0CcxOKOjQiUbO9bflNgMc6", "vgOlHPB", "HwmPNB85GvgAoMoeYjamrZVzdR67lGy5", "97hqk2lgYZuMaDxZXyhsH", "HXsRqxuQhTkLhvYebPxTHkiqTIKIJvDr", "Ck564rSLCSvbweXx55nzkdwgcjUocV6X", ""};
    public boolean A00 = false;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final LA A02;
    public final C1027Hi A03;
    public final InterfaceC2447pq A04;

    public C2449ps(C1027Hi c1027Hi, LA la, InterfaceC2447pq interfaceC2447pq) {
        this.A03 = c1027Hi;
        this.A04 = interfaceC2447pq;
        this.A02 = la;
    }

    public static C2449ps A00(C1027Hi c1027Hi, LA la, InterfaceC2447pq interfaceC2447pq) {
        Object objA0I = c1027Hi.A0I();
        if (objA0I == null) {
            objA0I = new C2449ps(c1027Hi, la, interfaceC2447pq);
            c1027Hi.A0P(objA0I);
        }
        C2449ps c2449ps = (C2449ps) objA0I;
        if (A05[7].length() == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[1] = "ORnMxFNfeMb5MzGsY9WSDmc8ng0pMJPu";
        strArr[4] = "9RL1elpbdMmSftIqEAaOH";
        return c2449ps;
    }

    public static boolean A01(C1027Hi c1027Hi) {
        if (C2272mv.A1g(c1027Hi)) {
            boolean zA0J = C2416pK.A0J(c1027Hi);
            if (A05[7].length() == 7) {
                throw new RuntimeException();
            }
            A05[5] = "ksJFyNHjKkO0Jin5EGXZGwAyRPDGXujW";
            if (zA0J) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public final C2448pr A02(LA la) {
        boolean z;
        if (C2272mv.A1m(this.A03)) {
            z = la.A2O() && A01(this.A03);
            return new C2448pr(z, z);
        }
        boolean zA2O = la.A2O();
        if (zA2O) {
            boolean shouldCreativeBeClickable = A01(this.A03);
            z = shouldCreativeBeClickable;
        }
        return new C2448pr(zA2O, z);
    }

    public final void A03() {
        this.A00 = false;
        this.A01.removeCallbacksAndMessages(null);
    }
}
