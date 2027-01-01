package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1871gJ {

    @Nullable
    public static HandlerC1870gI A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC1870gI A00(C1026Hh c1026Hh) {
        if (A00 == null) {
            A00 = new HandlerC1870gI(c1026Hh);
        }
        return A00;
    }

    public static void A01(C1026Hh c1026Hh) {
        if (AbstractC2275my.A0M(c1026Hh)) {
            A03(c1026Hh);
        }
    }

    public static void A02(C1026Hh c1026Hh) {
        if (AbstractC2275my.A0L(c1026Hh)) {
            A03(c1026Hh);
        }
    }

    public static void A03(C1026Hh c1026Hh) {
        if (A01.compareAndSet(false, true)) {
            ExecutorC2488qV.A01.execute(new C1074Je(c1026Hh));
        }
    }
}
