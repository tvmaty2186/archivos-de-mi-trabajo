package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements gr3 {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ m b;

    public j(f0 f0Var, m mVar) {
        this.a = f0Var;
        this.b = mVar;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        Object objCollect = this.a.collect(new i(ir3Var, this.b), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
