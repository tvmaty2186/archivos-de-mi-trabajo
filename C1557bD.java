package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1557bD {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C1554bA A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public C1557bD(C1554bA c1554bA, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j) {
        AbstractC1131Ln.A07(iArr.length == jArr2.length);
        AbstractC1131Ln.A07(jArr.length == jArr2.length);
        AbstractC1131Ln.A07(iArr2.length == jArr2.length);
        this.A03 = c1554bA;
        this.A06 = jArr;
        this.A05 = iArr;
        this.A00 = i2;
        this.A07 = jArr2;
        this.A04 = iArr2;
        this.A02 = j;
        this.A01 = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int A00(long j) {
        for (int i2 = N1.A0L(this.A07, j, true, false); i2 >= 0; i2--) {
            int startIndex = this.A04[i2];
            if ((startIndex & 1) != 0) {
                return i2;
            }
        }
        return -1;
    }

    public final int A01(long j) {
        for (int i2 = N1.A0K(this.A07, j, true, false); i2 < startIndex; i2++) {
            int startIndex = this.A04[i2];
            if ((startIndex & 1) != 0) {
                return i2;
            }
        }
        return -1;
    }
}
