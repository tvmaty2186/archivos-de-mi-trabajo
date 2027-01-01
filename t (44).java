package com.vungle.ads.internal.network;

import defpackage.bt0;
import defpackage.cg6;
import defpackage.kt0;
import defpackage.tu8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t extends tu8 {
    public final /* synthetic */ tu8 a;
    public final /* synthetic */ bt0 b;

    public t(tu8 tu8Var, bt0 bt0Var) {
        this.a = tu8Var;
        this.b = bt0Var;
    }

    @Override // defpackage.tu8
    public final long contentLength() {
        return this.b.b;
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        return this.a.contentType();
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) {
        kt0Var.getClass();
        kt0Var.J(this.b.Z());
    }
}
