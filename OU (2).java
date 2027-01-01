package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OU implements InterfaceC1575bV {
    public static final OU A01 = new OU();
    public final List<C1320Th> A00;

    public OU() {
        this.A00 = Collections.emptyList();
    }

    public OU(C1320Th c1320Th) {
        this.A00 = Collections.singletonList(c1320Th);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final List<C1320Th> A88(long j) {
        return j >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final long A8e(int i2) {
        AbstractC1131Ln.A07(i2 == 0);
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A8f() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1575bV
    public final int A9D(long j) {
        return j < 0 ? 0 : -1;
    }
}
