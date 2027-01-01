package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class C extends FrameLayout {
    public static final yg4 m;
    public final qr5 a;
    public final r b;
    public Function1 c;
    public Function1 d;
    public Function1 e;
    public Function1 f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1831i;
    public boolean j;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l k;
    public uq1 l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$2", f = "VastVideoPlayer.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k b;
        public final /* synthetic */ C c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, C c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = kVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                cv9 cv9VarIsPlaying = this.b.isPlaying();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.f fVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.f(this.c, this.b, 1);
                this.a = 1;
                if (cv9VarIsPlaying.collect(fVar, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$3", f = "VastVideoPlayer.kt", i = {}, l = {Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k b;
        public final /* synthetic */ C c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, C c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = kVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                cv9 cv9VarB = this.b.b();
                g gVar = new g(this.c, 0);
                this.a = 1;
                if (cv9VarB.collect(gVar, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$4", f = "VastVideoPlayer.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
    public final class e extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k b;
        public final /* synthetic */ C c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, C c, Continuation<? super e> continuation) {
            super(2, continuation);
            this.b = kVar;
            this.c = c;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                cv9 cv9VarF = this.b.f();
                g gVar = new g(this.c, 1);
                this.a = 1;
                Object objCollect = cv9VarF.collect(new kotlinx.coroutines.flow.y(gVar), this);
                if (objCollect != m55.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.a;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerView$onAttachedToWindow$6", f = "VastVideoPlayer.kt", i = {0, 1}, l = {339, 341}, m = "invokeSuspend", n = {MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW}, s = {"L$0", "L$0"})
    public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = kVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View viewC;
            View view;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.b.b(obj);
                viewC = this.c.c();
                if (viewC == null) {
                    return Unit.a;
                }
                viewC.setVisibility(4);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar = this.c;
                this.a = viewC;
                this.b = 1;
                if (kVar.e(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                View view2 = (View) this.a;
                kotlin.b.b(obj);
                viewC = view2;
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                view = (View) this.a;
                kotlin.b.b(obj);
            }
            view.setVisibility(4);
            view.setVisibility(0);
            return Unit.a;
            viewC.setVisibility(0);
            this.a = viewC;
            this.b = 2;
            if (l8c.e(50L, this) != coroutine_suspended) {
                view = viewC;
                view.setVisibility(4);
                view.setVisibility(0);
                return Unit.a;
            }
            return coroutine_suspended;
        }
    }

    static {
        pa2 pa2Var = ow2.a;
        m = b46.a;
    }

    public C(Context context, qr5 qr5Var, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar) {
        r rVar = new r(context, z, qVar);
        context.getClass();
        qr5Var.getClass();
        qVar.getClass();
        super(context);
        this.a = qr5Var;
        this.b = rVar;
        this.f1831i = true;
    }

    @Nullable
    public final Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> getOnError() {
        return this.f;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnIsPlaying() {
        return this.c;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnIsVisible() {
        return this.d;
    }

    @Nullable
    public final Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p, Unit> getOnProgressChanged() {
        return this.e;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k getVideoPlayer$moloco_sdk_release() {
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r rVar = this.b;
        rVar.getClass();
        qr5 qr5Var = this.a;
        qr5Var.getClass();
        Context context = rVar.a;
        boolean z = rVar.b;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVarA = com.moloco.sdk.service_locator.g.a();
        com.moloco.sdk.acm.recorder.b.Companion.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i iVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i(context, z, iVarA, qr5Var, com.moloco.sdk.acm.recorder.a.b());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l(iVar, rVar.c);
        this.k = lVar;
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), m));
        this.l = uq1VarB;
        StyledPlayerView styledPlayerView = iVar.l;
        if (styledPlayerView != null) {
            addView(styledPlayerView, new ViewGroup.LayoutParams(-1, -1));
        }
        ki1.C(uq1VarB, null, null, new c(lVar, this, null), 3);
        ki1.C(uq1VarB, null, null, new d(lVar, this, null), 3);
        ki1.C(uq1VarB, null, null, new e(lVar, this, null), 3);
        String str = this.g;
        if (str != null) {
            lVar.a(str);
        }
        lVar.seekTo(this.f1830h);
        if (this.f1831i) {
            lVar.play();
        } else {
            lVar.pause();
        }
        lVar.b(this.j);
        ki1.C(uq1VarB, null, null, new f(lVar, null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.l;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.l = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar = this.k;
        if (lVar != null) {
            lVar.destroy();
        }
        this.k = null;
        removeAllViews();
        Function1 function1 = this.c;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void setMute(boolean z) {
        this.j = z;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar = this.k;
        if (lVar != null) {
            lVar.b(z);
        }
    }

    public final void setOnError(@Nullable Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l, Unit> function1) {
        this.f = function1;
    }

    public final void setOnIsPlaying(@Nullable Function1<? super Boolean, Unit> function1) {
        this.c = function1;
    }

    public final void setOnIsVisible(@Nullable Function1<? super Boolean, Unit> function1) {
        this.d = function1;
    }

    public final void setOnProgressChanged(@Nullable Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p, Unit> function1) {
        this.e = function1;
    }

    public final void setPlay(boolean z) {
        this.f1831i = z;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar = this.k;
        if (lVar != null) {
            if (z) {
                lVar.play();
            } else {
                lVar.pause();
            }
        }
    }

    public final void setUri(@NotNull String str) {
        str.getClass();
        this.g = str;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar = this.k;
        if (lVar != null) {
            lVar.a(str);
            lVar.seekTo(this.f1830h);
            if (this.f1831i) {
                lVar.play();
            } else {
                lVar.pause();
            }
            lVar.b(this.j);
        }
    }

    public static /* synthetic */ void getVideoPlayer$moloco_sdk_release$annotations() {
    }
}
