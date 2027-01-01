package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1638cW implements Comparable<C1638cW> {
    public final int A00;
    public final C1629cN A01;

    public C1638cW(int i2, C1629cN c1629cN) {
        this.A00 = i2;
        this.A01 = c1629cN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1638cW c1638cW) {
        return Integer.compare(this.A00, c1638cW.A00);
    }
}
