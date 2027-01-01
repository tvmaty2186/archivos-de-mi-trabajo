package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1593bn {
    public C1587bh A00;
    public C1589bj A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C1591bl> A08 = new SparseArray<>();
    public final SparseArray<C1586bg> A06 = new SparseArray<>();
    public final SparseArray<C1588bi> A07 = new SparseArray<>();
    public final SparseArray<C1586bg> A04 = new SparseArray<>();
    public final SparseArray<C1588bi> A05 = new SparseArray<>();

    public C1593bn(int i2, int i3) {
        this.A03 = i2;
        this.A02 = i3;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
