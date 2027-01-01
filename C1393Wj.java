package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1393Wj {
    public final int A00;
    public final C1335Tx A01;
    public final Object A02;
    public final C1223Ph[] A03;
    public final RA[] A04;

    public C1393Wj(C1223Ph[] c1223PhArr, RA[] raArr, C1335Tx c1335Tx, Object obj) {
        this.A03 = c1223PhArr;
        this.A04 = (RA[]) raArr.clone();
        this.A01 = c1335Tx;
        this.A02 = obj;
        this.A00 = c1223PhArr.length;
    }

    public final boolean A00(int i2) {
        return this.A03[i2] != null;
    }

    public final boolean A01(C1393Wj c1393Wj, int i2) {
        return c1393Wj != null && N1.A1E(this.A03[i2], c1393Wj.A03[i2]) && N1.A1E(this.A04[i2], c1393Wj.A04[i2]);
    }
}
