package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1195Oa implements Comparable<C1195Oa> {
    public int A00;
    public long A01;
    public Object A02;
    public final PS A03;

    public C1195Oa(PS ps) {
        this.A03 = ps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1195Oa c1195Oa) {
        if ((this.A02 == null) != (c1195Oa.A02 == null)) {
            return this.A02 != null ? -1 : 1;
        }
        if (this.A02 == null) {
            return 0;
        }
        int i2 = this.A00 - c1195Oa.A00;
        if (i2 != 0) {
            return i2;
        }
        int comparePeriodIndex = N1.A08(this.A01, c1195Oa.A01);
        return comparePeriodIndex;
    }

    public final void A01(int i2, long j, Object obj) {
        this.A00 = i2;
        this.A01 = j;
        this.A02 = obj;
    }
}
