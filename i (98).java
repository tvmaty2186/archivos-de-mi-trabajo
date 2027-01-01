package com.vungle.ads.internal.network;

import defpackage.bt0;
import defpackage.lt0;
import defpackage.my3;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i extends my3 {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, lt0 lt0Var) {
        super(lt0Var);
        this.a = jVar;
    }

    @Override // defpackage.my3, defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        try {
            return super.read(bt0Var, j);
        } catch (IOException e) {
            this.a.a(e);
            throw e;
        }
    }
}
