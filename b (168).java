package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import defpackage.abc;
import defpackage.cv9;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class b extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f1710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.model.z f1711i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n j;
    public final o0 k;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v l;
    public final com.moloco.sdk.internal.b m;
    public final uq1 n;
    public final com.moloco.sdk.internal.services.w o;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p p;
    public final String q;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j r;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m s;
    public O t;
    public z u;
    public G v;
    public final y w;
    public final kotlinx.coroutines.flow.f0 x;
    public final gn8 y;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$destroy$1", f = "AggregatedBanner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class C0334b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public C0334b(Continuation<? super C0334b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0334b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0334b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            b.super.destroy();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C bannerImpl = b.this.getBannerImpl();
            if (bannerImpl != null) {
                bannerImpl.destroy();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, com.moloco.sdk.internal.ortb.model.z zVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n nVar, o0 o0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, com.moloco.sdk.internal.b bVar, uq1 uq1Var, com.moloco.sdk.internal.services.w wVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p pVar) {
        super(context, uq1Var);
        context.getClass();
        iVar.getClass();
        o0Var.getClass();
        vVar.getClass();
        bVar.getClass();
        wVar.getClass();
        pVar.getClass();
        this.f1710h = context;
        this.f1711i = zVar;
        this.j = nVar;
        this.k = o0Var;
        this.l = vVar;
        this.m = bVar;
        this.n = uq1Var;
        this.o = wVar;
        this.p = pVar;
        this.q = "AggregatedBanner";
        setTag("MolocoAggregatedBannerView");
        this.r = null;
        this.w = new y(this, iVar);
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.x = f0VarD;
        this.y = new gn8(f0VarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> getBannerImpl() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<?> c = this.t;
        return (c == null && (c = this.u) == null) ? this.v : c;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public final void d() {
        setAdView(getBannerImpl());
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        ki1.C(this.n, null, null, new C0334b(null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h getAdLoader() {
        return this.w;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.r;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f
    public final cv9 l() {
        return this.y;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public void setAdShowListener(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m mVar) {
        this.s = mVar;
        O o = this.t;
        if (o != null) {
            o.setAdShowListener(mVar);
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C c = this.u;
        if (c == null) {
            c = this.v;
        }
        if (c != null) {
            c.setAdShowListener(mVar);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m getAdShowListener() {
        return this.s;
    }
}
