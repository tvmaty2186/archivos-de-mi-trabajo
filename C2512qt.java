package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2512qt {
    public static C2512qt A02;
    public final C0992Fz A00;
    public final C2514qv A01;

    public C2512qt(C1027Hi c1027Hi, Executor executor, C2214ly c2214ly) {
        this.A01 = new C2514qv(c1027Hi);
        this.A00 = new C0992Fz(executor, c2214ly, c1027Hi);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C1027Hi c1027Hi, Executor executor, C2214ly c2214ly) {
        if (!C2272mv.A1c(c1027Hi)) {
            return;
        }
        if (A02 == null) {
            A02 = new C2512qt(c1027Hi, executor, c2214ly);
            A02.A00();
        } else {
            A02.A02(c2214ly);
        }
    }

    private void A02(C2214ly c2214ly) {
        this.A00.A07(c2214ly);
    }
}
