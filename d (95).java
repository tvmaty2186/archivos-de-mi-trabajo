package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o;
import defpackage.abc;
import defpackage.bf0;
import defpackage.bf3;
import defpackage.cv9;
import defpackage.g67;
import defpackage.hf6;
import defpackage.j2b;
import defpackage.jna;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.px8;
import defpackage.sf3;
import defpackage.t92;
import defpackage.td6;
import defpackage.ws1;
import defpackage.y02;
import defpackage.yt9;
import defpackage.zz0;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements k {
    public final TextureView a;
    public final boolean b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i c;
    public sf3 d;
    public final f0 e;
    public final f0 f;
    public final f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f1878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f1879i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$1", f = "SimplifiedExoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ i c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e eVar, Continuation<? super Unit> continuation) {
            return ((a) create(eVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.c, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e) this.b).a;
            i iVar = this.c;
            if (z) {
                yt9 yt9Var = iVar.w;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                iVar.w = ki1.C(iVar.e, null, null, new g(iVar, null), 3);
            } else {
                yt9 yt9Var2 = iVar.w;
                if (yt9Var2 != null) {
                    yt9Var2.h(null);
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, i.class, "initOrResumeExoPlayer", "initOrResumeExoPlayer()V", 0);
        }

        public final void a() {
            i iVar = (i) this.receiver;
            iVar.getClass();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Init exo player", null, false, 12, null);
            StyledPlayerView styledPlayerView = iVar.l;
            if (styledPlayerView == null) {
                return;
            }
            iVar.s = false;
            if (iVar.p == null) {
                bf3 bf3Var = new bf3(iVar.a);
                Looper looper = iVar.o;
                jna.h(!bf3Var.s);
                looper.getClass();
                bf3Var.g = looper;
                jna.h(!bf3Var.s);
                bf3Var.q = true;
                jna.h(!bf3Var.s);
                bf3Var.s = true;
                sf3 sf3Var = new sf3(bf3Var);
                styledPlayerView.setPlayer(sf3Var);
                iVar.p = sf3Var;
                sf3Var.M(false);
                sf3Var.a(iVar.t);
                sf3Var.T(iVar.n ? 0.0f : 1.0f);
                iVar.a(sf3Var, iVar.m);
                y02.q(sf3Var, iVar.v, false);
                if (iVar.r) {
                    sf3Var.M(true);
                } else {
                    sf3Var.M(false);
                }
                if (Intrinsics.b(iVar.g.getValue(), m.a)) {
                    o oVar = new o(sf3Var.p());
                    f0 f0Var = iVar.f;
                    f0Var.getClass();
                    f0Var.k(null, oVar);
                }
            }
            View view = styledPlayerView.d;
            if (view instanceof GLSurfaceView) {
                ((GLSurfaceView) view).onResume();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, i.class, "disposeExoPlayer", "disposeExoPlayer()V", 0);
        }

        public final void a() {
            ((i) this.receiver).d();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SimplifiedExoPlayer$startPlaybackProgressJob$1", f = "SimplifiedExoPlayer.kt", i = {}, l = {TTAdConstant.VIDEO_INFO_CODE}, m = "invokeSuspend", n = {}, s = {})
    public final class g extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(i iVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.b = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((g) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 != 0 && i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            do {
                i iVar = this.b;
                sf3 sf3Var = iVar.p;
                if (sf3Var != null) {
                    n nVar = new n(sf3Var.k(), sf3Var.p());
                    f0 f0Var = iVar.f;
                    f0Var.getClass();
                    f0Var.k(null, nVar);
                }
                this.a = 1;
            } while (l8c.e(500L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public d(TextureView textureView, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar, com.moloco.sdk.internal.publisher.nativead.parser.a aVar) {
        this.a = textureView;
        this.b = z;
        this.c = iVar;
        f0 f0VarD = abc.d(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e(false, true, true));
        this.e = f0VarD;
        this.f = f0VarD;
        this.g = abc.d(m.a);
        this.f1878h = abc.d(null);
        c cVar = new c(this);
        this.f1879i = cVar;
        sf3 sf3Var = (sf3) aVar.invoke();
        sf3Var.S(textureView);
        sf3Var.T(0.0f);
        sf3Var.l.a(cVar);
        this.d = sf3Var;
    }

    public static boolean d(sf3 sf3Var) {
        return sf3Var.r() == 3 || sf3Var.r() == 4;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void a(String str) throws Throwable {
        sf3 sf3Var = this.d;
        if (sf3Var == null || str == null) {
            return;
        }
        try {
            if (this.b) {
                bf0 bf0VarA = new t92(new hf6(21, str, this)).a(td6.a(str));
                sf3Var.Y();
                List listSingletonList = Collections.singletonList(bf0VarA);
                sf3Var.Y();
                sf3Var.K(listSingletonList);
            } else {
                sf3Var.J(td6.a(str));
            }
            sf3Var.B();
        } catch (Exception e2) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "BlurBackgroundVideoPlayer", "Failed to set background media item", e2, false, 8, null);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void b(boolean z) {
        sf3 sf3Var = this.d;
        if (sf3Var != null) {
            sf3Var.T(z ? 0.0f : 1.0f);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final View c() {
        return this.a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        sf3 sf3Var = this.d;
        if (sf3Var != null) {
            sf3Var.D(this.f1879i);
            sf3Var.C();
        }
        this.d = null;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final Object e(Continuation continuation) {
        sf3 sf3Var = this.d;
        if (sf3Var == null) {
            return Unit.a;
        }
        if (d(sf3Var)) {
            return Unit.a;
        }
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        b bVar = new b(this, sf3Var, zz0Var);
        sf3Var.l.a(bVar);
        if (d(sf3Var)) {
            sf3Var.D(bVar);
            if (zz0Var.t() instanceof g67) {
                px8 px8Var = Result.Companion;
                zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
        zz0Var.y(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.a(sf3Var, bVar, 0));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 f() {
        return this.f1878h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 isPlaying() {
        return this.f;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void pause() {
        sf3 sf3Var = this.d;
        if (sf3Var != null) {
            sf3Var.M(false);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void play() {
        sf3 sf3Var = this.d;
        if (sf3Var != null) {
            sf3Var.M(true);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void seekTo(long j) {
        sf3 sf3Var = this.d;
        if (sf3Var != null) {
            y02.q(sf3Var, j, false);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 b() {
        return this.g;
    }
}
