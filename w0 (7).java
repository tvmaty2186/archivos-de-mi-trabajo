package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.content.Context;
import defpackage.qr5;
import defpackage.u44;
import defpackage.y44;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w0 implements Function2 {
    public final /* synthetic */ qr5 a;
    public final /* synthetic */ u44 b;
    public final /* synthetic */ u44 c;
    public final /* synthetic */ u44 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ y44 f;
    public final /* synthetic */ i0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q f1855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f1856i;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0 j;
    public final /* synthetic */ Function0 k;

    public /* synthetic */ w0(qr5 qr5Var, u44 u44Var, u44 u44Var2, u44 u44Var3, Function2 function2, v0 v0Var, i0 i0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0 o0Var, Function0 function0) {
        this.a = qr5Var;
        this.b = u44Var;
        this.c = u44Var2;
        this.d = u44Var3;
        this.e = function2;
        this.f = v0Var;
        this.g = i0Var;
        this.f1855h = qVar;
        this.f1856i = z;
        this.j = o0Var;
        this.k = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = (Context) obj;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) obj2;
        context.getClass();
        tVar.getClass();
        return new y(context, tVar, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1855h, this.f1856i, this.j, this.k);
    }
}
