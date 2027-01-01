package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1554bA {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final VC A07;
    public final long[] A08;
    public final long[] A09;
    public final C1555bB[] A0A;

    public C1554bA(int i2, int i3, long j, long j2, long j3, VC vc, int i4, C1555bB[] c1555bBArr, int i5, long[] jArr, long[] jArr2) {
        this.A00 = i2;
        this.A03 = i3;
        this.A06 = j;
        this.A05 = j2;
        this.A04 = j3;
        this.A07 = vc;
        this.A02 = i4;
        this.A0A = c1555bBArr;
        this.A01 = i5;
        this.A08 = jArr;
        this.A09 = jArr2;
    }

    public final C1555bB A00(int i2) {
        if (this.A0A == null) {
            return null;
        }
        return this.A0A[i2];
    }
}
