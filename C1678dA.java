package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1678dA {
    public final int A00;
    public final long A01;

    public C1678dA(int i2, long j) {
        this.A00 = i2;
        this.A01 = j;
    }

    public static C1678dA A00(Q9 q9, C1153Mk c1153Mk) throws IOException {
        q9.AI6(c1153Mk.A0l(), 0, 8);
        c1153Mk.A0f(0);
        int iA0C = c1153Mk.A0C();
        long size = c1153Mk.A0O();
        return new C1678dA(iA0C, size);
    }
}
