package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1463Zg {
    public final ZP A00;

    public abstract boolean A0B(C1153Mk c1153Mk) throws L9;

    public abstract boolean A0C(C1153Mk c1153Mk, long j) throws L9;

    public AbstractC1463Zg(ZP zp) {
        this.A00 = zp;
    }

    public final boolean A00(C1153Mk c1153Mk, long j) throws L9 {
        return A0B(c1153Mk) && A0C(c1153Mk, j);
    }
}
