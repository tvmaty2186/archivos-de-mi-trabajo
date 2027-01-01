package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import defpackage.as6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.h {
    public final /* synthetic */ as6 k;

    /* JADX WARN: Illegal instructions before constructor call */
    public q0(Context context, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i iVar, as6 as6Var, String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.r rVar) {
        this.k = as6Var;
        int i2 = 9;
        super(context, str, rVar, new com.moloco.sdk.service_locator.i(i2), new com.moloco.sdk.acm.http.b(8), new com.moloco.sdk.acm.http.b(i2), p0Var, false, iVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.h
    public final void g() {
        if (this.f1741i == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.t.Expanded) {
            f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.t.Default);
        }
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.f0 f0Var = (kotlinx.coroutines.flow.f0) this.k;
        f0Var.getClass();
        f0Var.k(null, bool);
    }
}
