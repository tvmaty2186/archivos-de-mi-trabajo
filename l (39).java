package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import defpackage.gr3;
import defpackage.ir3;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ l(f0 f0Var, int i2) {
        this.a = i2;
        this.b = f0Var;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        int i2 = this.a;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                Object objCollect = f0Var.collect(new k(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            default:
                Object objCollect2 = f0Var.collect(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.v(ir3Var), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
        }
    }
}
