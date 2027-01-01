package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c;
import defpackage.bs3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class O extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f1708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i f1709i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u j;
    public final o0 k;
    public final ws1 l;
    public final n m;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j n;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m o;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastBannerView$listenToPlayerEvents$1", f = "VastBannerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar, Continuation<? super Unit> continuation) {
            return ((b) create(eVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = O.this.new b(continuation);
            bVar.b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e) this.b;
            if (Intrinsics.b(eVar, c.g)) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener = O.this.getAdShowListener();
                if (adShowListener != null) {
                    adShowListener.a(true);
                }
            } else if (!Intrinsics.b(eVar, c.f1825h)) {
                if (Intrinsics.b(eVar, c.b)) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener2 = O.this.getAdShowListener();
                    if (adShowListener2 != null) {
                        adShowListener2.a(false);
                    }
                } else if (Intrinsics.b(eVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a)) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener3 = O.this.getAdShowListener();
                    if (adShowListener3 != null) {
                        adShowListener3.c();
                    }
                } else if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener4 = O.this.getAdShowListener();
                    if (adShowListener4 != null) {
                        adShowListener4.a(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) eVar).a);
                    }
                } else if (!Intrinsics.b(eVar, c.e) && !Intrinsics.b(eVar, c.a) && !Intrinsics.b(eVar, c.c) && !Intrinsics.b(eVar, c.f) && !Intrinsics.b(eVar, c.d)) {
                    l2c.g();
                    return null;
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar, o0 o0Var, uq1 uq1Var, n nVar) {
        super(context, uq1Var);
        context.getClass();
        iVar.getClass();
        o0Var.getClass();
        uq1Var.getClass();
        this.f1708h = context;
        this.f1709i = iVar;
        this.j = uVar;
        this.k = o0Var;
        this.l = uq1Var;
        this.m = nVar;
        setTag("MolocoVastBannerView");
        this.n = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.VAST;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public final void d() {
        kotlinx.coroutines.flow.b0 b0Var;
        com.moloco.sdk.internal.n0 n0Var = getAdLoader().g;
        if (n0Var instanceof com.moloco.sdk.internal.l0) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((com.moloco.sdk.internal.l0) n0Var).a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener = getAdShowListener();
            if (adShowListener != null) {
                adShowListener.a(cVar);
                return;
            }
            return;
        }
        if (!(n0Var instanceof com.moloco.sdk.internal.m0)) {
            l2c.g();
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((com.moloco.sdk.internal.m0) n0Var).a;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar = this.j;
        boolean z = uVar.a;
        Boolean bool = uVar.b;
        int i2 = uVar.c;
        int i3 = uVar.d;
        int i4 = uVar.e;
        boolean z2 = uVar.f;
        boolean z3 = uVar.g;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar = uVar.k;
        o0 o0Var = this.k;
        o0Var.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVarF = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.f(aVar, o0Var, this.f1708h, this.f1709i, z, bool, i2, i3, i4, z2, z3, lVar, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.e(o0Var));
        this.o = mVarF;
        try {
            setAdView((View) uVar.f1896h.invoke(this.f1708h, mVarF));
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar = this.o;
            if (mVar != null && (b0Var = mVar.f1827i) != null) {
                kotlinx.coroutines.flow.e.o(new bs3(b0Var, new b(null), 1), this.l);
            }
            mVarF.g();
        } catch (ClassNotFoundException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastBannerView", "Compose dependency not available, cannot render VAST banner ad", e, false, 8, null);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener2 = getAdShowListener();
            if (adShowListener2 != null) {
                adShowListener2.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_COMPOSE_VIEW_NOT_AVAILABLE);
            }
        } catch (NoClassDefFoundError e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastBannerView", "Compose dependency not available, cannot render VAST banner ad", e2, false, 8, null);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t adShowListener3 = getAdShowListener();
            if (adShowListener3 != null) {
                adShowListener3.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_COMPOSE_VIEW_NOT_AVAILABLE);
            }
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        super.destroy();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar = this.o;
        if (mVar != null) {
            mVar.destroy();
        }
        this.o = null;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public n getAdLoader() {
        return this.m;
    }
}
