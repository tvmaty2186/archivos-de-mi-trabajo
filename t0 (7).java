package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import defpackage.abc;
import defpackage.cv9;
import defpackage.ki1;
import defpackage.ws1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h {
    public final ws1 a;
    public final com.moloco.sdk.internal.ortb.model.z b;
    public final l0 c;
    public final Function1 d;
    public final kotlinx.coroutines.flow.f0 e;
    public final kotlinx.coroutines.flow.f0 f;
    public com.moloco.sdk.internal.n0 g;

    public t0(ws1 ws1Var, com.moloco.sdk.internal.ortb.model.z zVar, l0 l0Var, Function1 function1) {
        ws1Var.getClass();
        this.a = ws1Var;
        this.b = zVar;
        this.c = l0Var;
        this.d = function1;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.e = f0VarD;
        this.f = f0VarD;
        this.g = new com.moloco.sdk.internal.l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        ki1.C(this.a, null, null, new y.a(this, gVar, j, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.f;
    }
}
