package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.abc;
import defpackage.b46;
import defpackage.gn8;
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
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class l extends FrameLayout {
    public static final yg4 k;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f a;
    public final Function0 b;
    public final C c;
    public final Function0 d;
    public uq1 e;
    public final kotlinx.coroutines.flow.f0 f;
    public final kotlinx.coroutines.flow.f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GestureDetector f1844i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b j;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j.class, "onVastPrivacyIconDisplayed", "onVastPrivacyIconDisplayed()V", 0);
        }

        public final void a() {
            Function0 function0 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j) this.receiver)).y.f;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j.class, "onVastPrivacyIconClick", "onVastPrivacyIconClick()V", 0);
        }

        public final void a() {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.w wVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j) this.receiver)).y;
            String str = wVar.b;
            if (str != null) {
                Function0 function0 = wVar.e;
                if (function0 != null) {
                    function0.invoke();
                }
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0) wVar.d).a(str);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class c extends FunctionReferenceImpl implements u44 {
        public static final c a = new c();

        public c() {
            super(3, c0.class, "defaultBlurredVideoBackgroundView", "defaultBlurredVideoBackgroundView(Landroid/content/Context;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/linear/LinearViewModel;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/ViewVisibilityTracker;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/linear/blur/BlurredVideoBackgroundView;", 1);
        }

        @Override // defpackage.u44
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b invoke(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar) {
            context.getClass();
            jVar.getClass();
            qVar.getClass();
            return c0.g(context, jVar, qVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class d extends FunctionReferenceImpl implements Function2<Context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b> {
        public static final d a = new d();

        public d() {
            super(2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.class, "defaultFreezeFrameOverlayView", "defaultFreezeFrameOverlayView(Landroid/content/Context;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/linear/LinearViewModel;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/linear/freeze/FreezeFrameOverlayView;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b invoke(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j jVar) {
            context.getClass();
            jVar.getClass();
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.c(context, jVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> {
        public e(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j.class, "onError", "onError(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/errors/VastAdShowError;)V", 0);
        }

        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l lVar) {
            lVar.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j) this.receiver);
            fVar.getClass();
            fVar.f(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c(lVar));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public f(Object obj) {
            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j.class, "onMuteChange", "onMuteChange(Z)V", 0);
        }

        public final void a(boolean z) {
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j) this.receiver)).j(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearView$isPlayerPlayingFlow$1", f = "Linear.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class h extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ boolean b;
        public /* synthetic */ Object c;

        public h(Continuation<? super h> continuation) {
            super(3, continuation);
        }

        public final Object a(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar, Continuation<? super Boolean> continuation) {
            h hVar = new h(continuation);
            hVar.b = z;
            hVar.c = pVar;
            return hVar.invokeSuspend(Unit.a);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj2, (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return Boxing.boxBoolean(this.b || !(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) this.c) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l));
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearView$onAttachedToWindow$1", f = "Linear.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class i extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((i) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            l.this.a.f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.c);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearView$onAttachedToWindow$2", f = "Linear.kt", i = {}, l = {TTAdConstant.VIDEO_COVER_URL_CODE}, m = "invokeSuspend", n = {}, s = {})
    public final class j extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((j) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                l lVar = l.this;
                gn8 gn8Var = lVar.a.p;
                g0 g0Var = new g0(lVar, 0);
                this.a = 1;
                if (gn8Var.a.collect(g0Var, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.LinearView$onAttachedToWindow$3", f = "Linear.kt", i = {}, l = {CommonGatewayClient.CODE_TOO_MANY_REQUESTS}, m = "invokeSuspend", n = {}, s = {})
    public final class k extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((k) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                l lVar = l.this;
                kotlinx.coroutines.flow.f0 f0Var = lVar.a.n;
                g0 g0Var = new g0(lVar, 1);
                this.a = 1;
                if (f0Var.collect(g0Var, this) == coroutine_suspended) {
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
        k = b46.a.e;
    }

    public l(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar, Function0 function0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, qr5 qr5Var, u44 u44Var, u44 u44Var2, u44 u44Var3, Function2 function2, Function0 function1) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k kVar;
        q qVar2;
        View view;
        n nVar;
        C c2 = new C(context, qr5Var, fVar.t, qVar);
        c cVar = c.a;
        d dVar = d.a;
        context.getClass();
        qVar.getClass();
        qr5Var.getClass();
        function1.getClass();
        dVar.getClass();
        super(context);
        this.a = fVar;
        this.b = function0;
        this.c = c2;
        this.d = function1;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.f = f0VarD;
        kotlinx.coroutines.flow.f0 f0VarD2 = abc.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a);
        this.g = f0VarD2;
        this.f1843h = abc.d(Boolean.TRUE);
        final int i2 = 0;
        this.f1844i = new GestureDetector(context, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b(new Function2(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.e0
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i3 = i2;
                l lVar = this.b;
                switch (i3) {
                    case 0:
                        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj;
                        yg4 yg4Var = l.k;
                        fVar2.getClass();
                        ((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj2).getClass();
                        Function0 function3 = lVar.b;
                        if (function3 != null) {
                            function3.invoke();
                        } else {
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar3 = lVar.a;
                            fVar3.getClass();
                            fVar3.i(true, fVar2);
                        }
                        break;
                    default:
                        c cVar2 = (c) obj;
                        a$a$c$a a_a_c_a = (a$a$c$a) obj2;
                        yg4 yg4Var2 = l.k;
                        cVar2.getClass();
                        a_a_c_a.getClass();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar4 = lVar.a;
                        fVar4.h(cVar2);
                        fVar4.g(a_a_c_a);
                        break;
                }
                return Unit.a;
            }
        }));
        View view2 = new View(context);
        view2.setClickable(false);
        view2.setFocusable(false);
        view2.setImportantForAccessibility(2);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar = (!fVar.e || cVar == null) ? null : (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b) cVar.invoke(context, fVar, qVar);
        this.j = bVar;
        View view3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b) dVar.invoke(context, fVar);
        final int i3 = 0;
        c2.setOnIsPlaying(new Function1(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f0
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var = lVar.a.B;
                        f0Var.getClass();
                        f0Var.k(null, bool);
                        kotlinx.coroutines.flow.f0 f0Var2 = lVar.f;
                        f0Var2.getClass();
                        f0Var2.k(null, bool);
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = lVar.a;
                        if (zBooleanValue) {
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h hVar = fVar2.E;
                            if (Integer.compare(hVar.e ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                                hVar.a(((long) hVar.e) & 4294967295L);
                            }
                        } else {
                            fVar2.a();
                        }
                        break;
                    case 2:
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                        yg4 yg4Var = l.k;
                        pVar.getClass();
                        lVar.a.d(pVar);
                        kotlinx.coroutines.flow.f0 f0Var3 = lVar.g;
                        f0Var3.getClass();
                        f0Var3.k(null, pVar);
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        boolean zBooleanValue2 = bool2.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var4 = lVar.f1843h;
                        f0Var4.getClass();
                        f0Var4.k(null, bool2);
                        lVar.c.setPlay(zBooleanValue2);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar2 = lVar.j;
                        if (zBooleanValue2) {
                            if (bVar2 != null) {
                                bVar2.o = true;
                                bVar2.a();
                            }
                        } else if (bVar2 != null) {
                            bVar2.o = false;
                            bVar2.a();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        final int i4 = 1;
        c2.setOnIsVisible(new Function1(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f0
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var = lVar.a.B;
                        f0Var.getClass();
                        f0Var.k(null, bool);
                        kotlinx.coroutines.flow.f0 f0Var2 = lVar.f;
                        f0Var2.getClass();
                        f0Var2.k(null, bool);
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = lVar.a;
                        if (zBooleanValue) {
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h hVar = fVar2.E;
                            if (Integer.compare(hVar.e ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                                hVar.a(((long) hVar.e) & 4294967295L);
                            }
                        } else {
                            fVar2.a();
                        }
                        break;
                    case 2:
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                        yg4 yg4Var = l.k;
                        pVar.getClass();
                        lVar.a.d(pVar);
                        kotlinx.coroutines.flow.f0 f0Var3 = lVar.g;
                        f0Var3.getClass();
                        f0Var3.k(null, pVar);
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        boolean zBooleanValue2 = bool2.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var4 = lVar.f1843h;
                        f0Var4.getClass();
                        f0Var4.k(null, bool2);
                        lVar.c.setPlay(zBooleanValue2);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar2 = lVar.j;
                        if (zBooleanValue2) {
                            if (bVar2 != null) {
                                bVar2.o = true;
                                bVar2.a();
                            }
                        } else if (bVar2 != null) {
                            bVar2.o = false;
                            bVar2.a();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        final int i5 = 2;
        c2.setOnProgressChanged(new Function1(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f0
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var = lVar.a.B;
                        f0Var.getClass();
                        f0Var.k(null, bool);
                        kotlinx.coroutines.flow.f0 f0Var2 = lVar.f;
                        f0Var2.getClass();
                        f0Var2.k(null, bool);
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = lVar.a;
                        if (zBooleanValue) {
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h hVar = fVar2.E;
                            if (Integer.compare(hVar.e ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                                hVar.a(((long) hVar.e) & 4294967295L);
                            }
                        } else {
                            fVar2.a();
                        }
                        break;
                    case 2:
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                        yg4 yg4Var = l.k;
                        pVar.getClass();
                        lVar.a.d(pVar);
                        kotlinx.coroutines.flow.f0 f0Var3 = lVar.g;
                        f0Var3.getClass();
                        f0Var3.k(null, pVar);
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        boolean zBooleanValue2 = bool2.booleanValue();
                        kotlinx.coroutines.flow.f0 f0Var4 = lVar.f1843h;
                        f0Var4.getClass();
                        f0Var4.k(null, bool2);
                        lVar.c.setPlay(zBooleanValue2);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar2 = lVar.j;
                        if (zBooleanValue2) {
                            if (bVar2 != null) {
                                bVar2.o = true;
                                bVar2.a();
                            }
                        } else if (bVar2 != null) {
                            bVar2.o = false;
                            bVar2.a();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        c2.setOnError(new e(fVar));
        c2.setUri(fVar.u);
        addView(view2, new FrameLayout.LayoutParams(-1, -1));
        if (bVar != null) {
            addView(bVar, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(c2, new FrameLayout.LayoutParams(-1, -1, 1));
        addView(view3, new FrameLayout.LayoutParams(-1, -1, 1));
        if (u44Var != null && (nVar = (n) u44Var.invoke(context, new kotlinx.coroutines.flow.a0(f0VarD, f0VarD2, new h(null)), fVar.n)) != null) {
            nVar.setOnMuteChange(new f(fVar));
            nVar.setOnButtonReplaced(new Function2(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.e0
                public final /* synthetic */ l b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    l lVar = this.b;
                    switch (i6) {
                        case 0:
                            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj;
                            yg4 yg4Var = l.k;
                            fVar2.getClass();
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f) obj2).getClass();
                            Function0 function3 = lVar.b;
                            if (function3 != null) {
                                function3.invoke();
                            } else {
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar3 = lVar.a;
                                fVar3.getClass();
                                fVar3.i(true, fVar2);
                            }
                            break;
                        default:
                            c cVar2 = (c) obj;
                            a$a$c$a a_a_c_a = (a$a$c$a) obj2;
                            yg4 yg4Var2 = l.k;
                            cVar2.getClass();
                            a_a_c_a.getClass();
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar4 = lVar.a;
                            fVar4.h(cVar2);
                            fVar4.g(a_a_c_a);
                            break;
                    }
                    return Unit.a;
                }
            });
            addView(nVar);
        }
        if (u44Var2 != null && (view = (w) u44Var2.invoke(context, f0VarD, f0VarD2)) != null) {
            addView(view);
        }
        if (u44Var3 != null && (qVar2 = (q) u44Var3.invoke(context, f0VarD, f0VarD2)) != null) {
            final int i6 = 3;
            qVar2.setOnShouldPlay(new Function1(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f0
                public final /* synthetic */ l b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = i6;
                    l lVar = this.b;
                    switch (i7) {
                        case 0:
                            Boolean bool = (Boolean) obj;
                            bool.booleanValue();
                            kotlinx.coroutines.flow.f0 f0Var = lVar.a.B;
                            f0Var.getClass();
                            f0Var.k(null, bool);
                            kotlinx.coroutines.flow.f0 f0Var2 = lVar.f;
                            f0Var2.getClass();
                            f0Var2.k(null, bool);
                            break;
                        case 1:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = lVar.a;
                            if (zBooleanValue) {
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.h hVar = fVar2.E;
                                if (Integer.compare(hVar.e ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                                    hVar.a(((long) hVar.e) & 4294967295L);
                                }
                            } else {
                                fVar2.a();
                            }
                            break;
                        case 2:
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                            yg4 yg4Var = l.k;
                            pVar.getClass();
                            lVar.a.d(pVar);
                            kotlinx.coroutines.flow.f0 f0Var3 = lVar.g;
                            f0Var3.getClass();
                            f0Var3.k(null, pVar);
                            break;
                        default:
                            Boolean bool2 = (Boolean) obj;
                            boolean zBooleanValue2 = bool2.booleanValue();
                            kotlinx.coroutines.flow.f0 f0Var4 = lVar.f1843h;
                            f0Var4.getClass();
                            f0Var4.k(null, bool2);
                            lVar.c.setPlay(zBooleanValue2);
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar2 = lVar.j;
                            if (zBooleanValue2) {
                                if (bVar2 != null) {
                                    bVar2.o = true;
                                    bVar2.a();
                                }
                            } else if (bVar2 != null) {
                                bVar2.o = false;
                                bVar2.a();
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            qVar2.setOnShouldReplay(function1);
            addView(qVar2);
        }
        if (function2 == null || (kVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k) function2.invoke(context, fVar.A)) == null) {
            return;
        }
        kVar.setOnDisplayed(new a(fVar));
        kVar.setOnClick(new b(fVar));
        addView(kVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        this.f1844i.onTouchEvent(motionEvent);
        return true;
    }

    @NotNull
    public final C getVideoPlayer$moloco_sdk_release() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), k));
        this.e = uq1VarB;
        ki1.C(uq1VarB, null, null, new i(null), 3);
        ki1.C(uq1VarB, null, null, new j(null), 3);
        ki1.C(uq1VarB, null, null, new k(null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.e;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.e = null;
    }
}
