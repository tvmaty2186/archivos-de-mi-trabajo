package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.b46;
import defpackage.ds5;
import defpackage.gn8;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.u44;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.xz8;
import defpackage.y44;
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class y extends FrameLayout {
    public static final yg4 q;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t a;
    public final qr5 b;
    public final u44 c;
    public final u44 d;
    public final u44 e;
    public final Function2 f;
    public final i0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q f1857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f1858i;
    public qr5 j;
    public uq1 k;
    public View l;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s m;
    public final com.moloco.sdk.internal.s n;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b o;
    public final View p;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class a extends FunctionReferenceImpl implements u44 {
        public static final a a = new a();

        public a() {
            super(3, h1.class, "defaultMuteButtonView", "defaultMuteButtonView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/MuteButtonView;", 1);
        }

        @Override // defpackage.u44
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
            context.getClass();
            gr3Var.getClass();
            gr3Var2.getClass();
            return new n(context, gr3Var, gr3Var2, 2040);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements u44 {
        public static final b a = new b();

        public b() {
            super(3, h1.class, "defaultProgressBarView", "defaultProgressBarView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/VastProgressBarView;", 1);
        }

        @Override // defpackage.u44
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
            context.getClass();
            gr3Var.getClass();
            gr3Var2.getClass();
            return h1.s(context, gr3Var, gr3Var2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Context, gr3, k> {
        public static final c a = new c();

        public c() {
            super(2, h1.class, "defaultVastIconView", "defaultVastIconView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/LinearVastIconView;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k invoke(Context context, gr3 gr3Var) {
            context.getClass();
            gr3Var.getClass();
            return h1.h(context, gr3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
        public e(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
        }

        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
            cVar.getClass();
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
        public f(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
        }

        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
            cVar.getClass();
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onCTA", "onCTA()V", 0);
        }

        public final void a() {
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).d();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastRendererView$onAttachedToWindow$1", f = "VastRenderer.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
    public final class h extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                y yVar = y.this;
                gn8 gn8Var = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) yVar.a).e;
                com.moloco.sdk.internal.publisher.a0 a0Var = new com.moloco.sdk.internal.publisher.a0(yVar, 9);
                this.a = 1;
                if (gn8Var.a.collect(a0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l57.j();
            return null;
        }
    }

    static {
        pa2 pa2Var = ow2.a;
        q = b46.a.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar, qr5 qr5Var, u44 u44Var, u44 u44Var2, u44 u44Var3, Function2 function2, y44 y44Var, i0 i0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0 o0Var, Function0 function0) {
        Context context2;
        com.moloco.sdk.internal.s sVar;
        super(context);
        context.getClass();
        tVar.getClass();
        this.a = tVar;
        this.b = qr5Var;
        this.c = u44Var;
        this.d = u44Var2;
        this.e = u44Var3;
        this.f = function2;
        this.g = i0Var;
        this.f1857h = qVar;
        this.f1858i = function0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar = null;
        if (y44Var != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) tVar;
            context2 = context;
            sVar = (com.moloco.sdk.internal.s) y44Var.invoke(context2, mVar.f, mVar.e, new f(tVar), new g(tVar));
        } else {
            context2 = context;
            sVar = null;
        }
        this.n = sVar;
        if (z) {
            bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(o0Var, context2);
            int dimensionPixelSize = bVar.getResources().getDimensionPixelSize(R.dimen.moloco_ad_badge_padding);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
            layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            bVar.setLayoutParams(layoutParams);
            bVar.setVisibility(8);
            bVar.setOnButtonRenderedListener(new e(tVar));
        }
        this.o = bVar;
        View view = new View(context2);
        view.setClickable(false);
        view.setFocusable(false);
        view.setImportantForAccessibility(2);
        this.p = view;
        setBackgroundColor(-16777216);
        setId(R.id.moloco_fullscreen_ad_view_id);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.l = view;
        if (sVar != null) {
            addView(sVar);
        }
        if (bVar != null) {
            addView(bVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qr5 lifecycle = this.b;
        if (lifecycle == null) {
            ds5 ds5VarD = xz8.D(this);
            lifecycle = ds5VarD != null ? ds5VarD.getLifecycle() : null;
            if (lifecycle == null) {
                lifecycle = ((com.moloco.sdk.internal.d) com.moloco.sdk.service_locator.h.c()).a;
            }
        }
        this.j = lifecycle;
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), q));
        this.k = uq1VarB;
        ki1.C(uq1VarB, null, null, new h(null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.k;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.k = null;
        this.j = null;
    }
}
