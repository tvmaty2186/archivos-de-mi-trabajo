package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import defpackage.abc;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.uq1;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public final i0 a;
    public final String b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i c;
    public final o0 d;
    public final Function0 e;
    public final Function0 f;
    public final f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gn8 f1876h;

    public w(i0 i0Var, Integer num, Integer num2, String str, uq1 uq1Var, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, o0 o0Var, Function0 function0, Function0 function1) {
        context.getClass();
        iVar.getClass();
        o0Var.getClass();
        this.a = i0Var;
        this.b = str;
        this.c = iVar;
        this.d = o0Var;
        this.e = function0;
        this.f = function1;
        f0 f0VarD = abc.d(null);
        this.g = f0VarD;
        ki1.C(uq1Var, null, null, new o.a(this, context, num, num2, null), 3);
        this.f1876h = kotlinx.coroutines.flow.e.u(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.l(f0VarD, 1), uq1Var, new e0(Long.MAX_VALUE), null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        f0 f0Var = this.g;
        t tVar = (t) f0Var.getValue();
        if (tVar != null) {
            tVar.destroy();
        }
        f0Var.j(null);
    }
}
