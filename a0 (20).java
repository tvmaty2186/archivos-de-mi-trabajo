package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.nn;
import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements u44 {
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function0 c;

    public a0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar, Function0 function0, Function0 function1) {
        this.a = sVar;
        this.b = function0;
        this.c = function1;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        al1 al1Var = (al1) obj2;
        ((Number) obj3).intValue();
        ((nn) obj).getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = this.a;
        if (sVar != null) {
            h1.r(sVar, this.b, this.c, null, al1Var, 0);
        }
        return Unit.a;
    }
}
