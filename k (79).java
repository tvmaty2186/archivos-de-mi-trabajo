package com.vungle.ads.internal.network;

import defpackage.cg6;
import defpackage.kx8;
import defpackage.lt0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends kx8 {
    public final cg6 a;
    public final long b;

    public k(cg6 cg6Var, long j) {
        this.a = cg6Var;
        this.b = j;
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        return this.b;
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        return this.a;
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
