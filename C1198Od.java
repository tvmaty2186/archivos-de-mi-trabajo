package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1198Od implements InterfaceC1575bV {
    public final long[] A00;
    public final C1320Th[] A01;

    public C1198Od(C1320Th[] c1320ThArr, long[] jArr) {
        this.A01 = c1320ThArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final List<C1320Th> A88(long j) {
        int iA0L = N1.A0L(this.A00, j, true, false);
        if (iA0L == -1 || this.A01[iA0L] == C1320Th.A0J) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.A01[iA0L]);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final long A8e(int i2) {
        boolean z = true;
        AbstractC1131Ln.A07(i2 >= 0);
        if (i2 >= this.A00.length) {
            z = false;
        }
        AbstractC1131Ln.A07(z);
        return this.A00[i2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A8f() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A9D(long j) {
        int iA0K = N1.A0K(this.A00, j, false, false);
        int index = this.A00.length;
        if (iA0K < index) {
            return iA0K;
        }
        return -1;
    }
}
