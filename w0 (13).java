package com.vungle.ads.internal;

import com.vungle.ads.internal.model.j3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends Lambda implements Function0 {
    public final /* synthetic */ y0 a;
    public final /* synthetic */ x0 b;
    public final /* synthetic */ com.vungle.ads.internal.model.i0 c;
    public final /* synthetic */ j3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var, x0 x0Var, com.vungle.ads.internal.model.i0 i0Var, j3 j3Var) {
        super(0);
        this.a = y0Var;
        this.b = x0Var;
        this.c = i0Var;
        this.d = j3Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y0.a(this.a, this.b, this.c, this.d);
        return Unit.a;
    }
}
