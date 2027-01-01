package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.view.InflateException;
import android.view.View;
import androidx.lifecycle.Lifecycle$State;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m;
import defpackage.abc;
import defpackage.b46;
import defpackage.bf0;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.g67;
import defpackage.gk1;
import defpackage.hf6;
import defpackage.m55;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qr5;
import defpackage.sf3;
import defpackage.t92;
import defpackage.td6;
import defpackage.uq1;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.y02;
import defpackage.yt9;
import defpackage.zz0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements k {
    public final Context a;
    public final boolean b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i c;
    public final com.moloco.sdk.acm.recorder.c d;
    public final uq1 e;
    public final f0 f;
    public final f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f1880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f0 f1881i;
    public final f0 j;
    public final f0 k;
    public final StyledPlayerView l;
    public String m;
    public boolean n;
    public final Looper o;
    public sf3 p;
    public f q;
    public boolean r;
    public boolean s;
    public final h t;
    public final com.facebook.login.j u;
    public long v;
    public yt9 w;

    public i(Context context, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar, qr5 qr5Var, com.moloco.sdk.acm.recorder.c cVar) {
        StyledPlayerView styledPlayerView;
        context.getClass();
        iVar.getClass();
        qr5Var.getClass();
        this.a = context;
        this.b = z;
        this.c = iVar;
        this.d = cVar;
        pa2 pa2Var = ow2.a;
        this.e = abc.b(b46.a);
        f0 f0VarD = abc.d(m.a);
        this.f = f0VarD;
        this.g = f0VarD;
        f0 f0VarD2 = abc.d(new e(false, true, true));
        this.f1880h = f0VarD2;
        this.f1881i = f0VarD2;
        f0 f0VarD3 = abc.d(null);
        this.j = f0VarD3;
        this.k = f0VarD3;
        try {
            styledPlayerView = new StyledPlayerView(context, null);
            styledPlayerView.setUseController(false);
        } catch (InflateException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "ExoPlayerView could not be instantiated.", e, false, 8, null);
            this.j.j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_EXOPLAYER_STYLED_PLAYER_VIEW_INFLATE_EXCEPTION_ERROR);
            styledPlayerView = null;
        }
        this.l = styledPlayerView;
        this.o = Looper.getMainLooper();
        kotlinx.coroutines.flow.e.o(new bs3(this.f1881i, new d.a(this, null), 1), this.e);
        this.t = new h(this);
        d.e eVar = new d.e(this);
        d.f fVar = new d.f(this);
        qr5Var.getClass();
        com.facebook.login.j jVar = new com.facebook.login.j();
        jVar.a = qr5Var;
        jVar.b = eVar;
        gk1 gk1Var = new gk1(3, jVar, fVar);
        jVar.c = gk1Var;
        qr5Var.a(gk1Var);
        Lifecycle$State lifecycle$StateB = qr5Var.b();
        if (lifecycle$StateB != Lifecycle$State.DESTROYED && !lifecycle$StateB.isAtLeast(Lifecycle$State.STARTED)) {
            eVar.invoke();
        }
        this.u = jVar;
    }

    public final void a(sf3 sf3Var, String str) {
        if (str == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "URI Source is empty", null, false, 12, null);
            return;
        }
        try {
            if (this.b) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Streaming is enabled", null, false, 12, null);
                bf0 bf0VarA = new t92(new hf6(22, str, this)).a(td6.a(str));
                sf3Var.Y();
                List listSingletonList = Collections.singletonList(bf0VarA);
                sf3Var.Y();
                sf3Var.K(listSingletonList);
            } else {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Streaming is disabled", null, false, 12, null);
                sf3Var.J(td6.a(str));
            }
            sf3Var.B();
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "ExoPlayer setMediaItem exception", e, false, 8, null);
            this.j.j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_EXOPLAYER_SET_MEDIA_ITEM_EXCEPTION_ERROR);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void b(boolean z) {
        this.n = z;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            sf3Var.T(z ? 0.0f : 1.0f);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final View c() {
        return this.l;
    }

    public final void d() {
        boolean z = true;
        this.s = true;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Disposing exo player", null, false, 12, null);
        StyledPlayerView styledPlayerView = this.l;
        if (styledPlayerView != null) {
            View view = styledPlayerView.d;
            if (view instanceof GLSurfaceView) {
                ((GLSurfaceView) view).onPause();
            }
            styledPlayerView.setPlayer(null);
        }
        sf3 sf3Var = this.p;
        long j = 0;
        long jP = sf3Var != null ? sf3Var.p() : 0L;
        sf3 sf3Var2 = this.p;
        boolean z2 = jP - (sf3Var2 != null ? sf3Var2.k() : 0L) > 0;
        sf3 sf3Var3 = this.p;
        if (sf3Var3 != null) {
            if (sf3Var3.r() != 4 && (sf3Var3.p() <= 0 || sf3Var3.k() < sf3Var3.p())) {
                z = false;
            }
            long jK = sf3Var3.k();
            long jP2 = sf3Var3.p();
            if (!z || jP2 <= 0) {
                j = jK;
            } else {
                long j2 = jP2 - 100;
                if (j2 >= 0) {
                    j = j2;
                }
            }
            this.v = j;
            sf3Var3.D(this.t);
            sf3Var3.C();
        }
        this.p = null;
        e eVar = new e(false, false, z2);
        f0 f0Var = this.f1880h;
        f0Var.getClass();
        f0Var.k(null, eVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        Sequence sequenceU;
        uq1 uq1Var = this.e;
        xh5 xh5Var = (xh5) uq1Var.a.get(xj6.f4567h);
        if (xh5Var != null && (sequenceU = xh5Var.U()) != null) {
            Iterator it = sequenceU.iterator();
            while (it.hasNext()) {
                ((xh5) it.next()).h(null);
            }
        }
        abc.m(uq1Var, null);
        this.u.destroy();
        d();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final Object e(Continuation continuation) {
        Object objS;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            int[] iArr = {3, 4};
            if (oz.t(iArr, sf3Var.r())) {
                objS = Unit.a;
            } else {
                zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                zz0Var.v();
                g gVar = new g(iArr, sf3Var, zz0Var);
                sf3Var.l.a(gVar);
                if (oz.t(iArr, sf3Var.r())) {
                    sf3Var.D(gVar);
                    if (zz0Var.t() instanceof g67) {
                        px8 px8Var = Result.Companion;
                        zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
                    }
                }
                zz0Var.y(new a(sf3Var, gVar, 1));
                objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
            }
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                return objS;
            }
        }
        return Unit.a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 f() {
        return this.k;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 isPlaying() {
        return this.f1881i;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void pause() {
        if (this.s) {
            return;
        }
        this.r = false;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            sf3Var.M(false);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void play() {
        if (this.s) {
            return;
        }
        this.r = true;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            sf3Var.M(true);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void seekTo(long j) {
        if (this.s) {
            return;
        }
        this.v = j;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            y02.q(sf3Var, j, false);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 b() {
        return this.g;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void a(String str) {
        this.m = str;
        sf3 sf3Var = this.p;
        if (sf3Var != null) {
            a(sf3Var, str);
        }
        this.r = false;
        this.v = 0L;
    }
}
