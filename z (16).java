package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import defpackage.uq1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class z extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i> {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f1892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v f1893i;
    public final com.facebook.l j;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j k;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n l;
    public final t0 m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super com.moloco.sdk.internal.n0>, Object>, SuspendFunction {
        public a(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n.class, "loadAndReadyMraid", "loadAndReadyMraid(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super com.moloco.sdk.internal.n0> continuation) {
            return ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n) this.receiver).d(continuation);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, z.class, "detachMraidViewFromAdViewWrapper", "detachMraidViewFromAdViewWrapper()V", 0);
        }

        public final void a() {
            z zVar = (z) this.receiver;
            int i2 = z.n;
            zVar.setAdView(null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, z.class, "attachMraidViewToAdViewWrapper", "attachMraidViewToAdViewWrapper()V", 0);
        }

        public final void a() {
            z zVar = (z) this.receiver;
            int i2 = z.n;
            zVar.d();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    public z(Context context, String str, o0 o0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, uq1 uq1Var) {
        com.facebook.l lVar = new com.facebook.l(23);
        context.getClass();
        str.getClass();
        o0Var.getClass();
        vVar.getClass();
        uq1Var.getClass();
        super(context, uq1Var);
        this.f1892h = context;
        this.f1893i = vVar;
        this.j = lVar;
        setTag("MolocoMraidBannerView");
        this.k = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.MRAID;
        b bVar = new b(this);
        c cVar = new c(this);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.e eVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.e(o0Var);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n nVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n(context, str, bVar, cVar, new com.moloco.sdk.acm.services.d(this, 19), new com.moloco.sdk.acm.db.b(this, 16), o0Var, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i(context, uq1Var, false), eVar);
        this.l = nVar;
        this.m = new t0(uq1Var, null, com.moloco.sdk.service_locator.a.a(), new a(nVar));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    public final void d() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.v vVar = this.l.g.f;
        this.j.getClass();
        FrameLayout frameLayoutA = com.facebook.l.a(this.f1892h, vVar);
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b) this.f1893i).a(frameLayoutA);
        setAdView(frameLayoutA);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        super.destroy();
        this.l.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.o
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j getCreativeType() {
        return this.k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C
    @NotNull
    public t0 getAdLoader() {
        return this.m;
    }
}
