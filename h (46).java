package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.exoplayer2.PlaybackException;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p;
import defpackage.j2b;
import defpackage.js1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.pu7;
import defpackage.sf3;
import defpackage.u44;
import defpackage.v10;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements pu7 {
    public final /* synthetic */ i a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.VisibilityAwareVideoPlayer$1", f = "VisibilityAwareVideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ boolean b;
        public /* synthetic */ boolean c;
        public final /* synthetic */ l d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l lVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.d = lVar;
        }

        public final Object a(boolean z, boolean z2, Continuation<? super Unit> continuation) {
            a aVar = new a(this.d, continuation);
            aVar.b = z;
            aVar.c = z2;
            return aVar.invokeSuspend(Unit.a);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = this.b;
            boolean z2 = this.c;
            if (z && z2) {
                this.d.a.play();
            } else {
                this.d.a.pause();
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.VisibilityAwareVideoPlayer$2", f = "VisibilityAwareVideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ boolean c;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        public final Object a(e eVar, boolean z, Continuation<? super e> continuation) {
            b bVar = new b(continuation);
            bVar.b = eVar;
            bVar.c = z;
            return bVar.invokeSuspend(Unit.a);
        }

        @Override // defpackage.u44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((e) obj, ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a == 0) {
                kotlin.b.b(obj);
                return e.a((e) this.b, this.c);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.VisibilityAwareVideoPlayer$3", f = "VisibilityAwareVideoPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<e, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ l c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l lVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.c = lVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e eVar, Continuation<? super Unit> continuation) {
            return ((c) create(eVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.c, continuation);
            cVar.b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.c.d.j((e) this.b);
            return Unit.a;
        }
    }

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // defpackage.pu7
    public final void g(boolean z) {
        i iVar = this.a;
        sf3 sf3Var = iVar.p;
        long jP = sf3Var != null ? sf3Var.p() : 0L;
        sf3 sf3Var2 = iVar.p;
        boolean z2 = jP - (sf3Var2 != null ? sf3Var2.k() : 0L) > 0;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "onIsPlayingChanged hasMore= " + z2, null, false, 12, null);
        f0 f0Var = iVar.f1880h;
        e eVar = new e(z, true, z2);
        f0Var.getClass();
        f0Var.k(null, eVar);
    }

    @Override // defpackage.pu7
    public final void i(int i2) {
        String strValueOf;
        if (i2 == 1) {
            strValueOf = "IDLE";
        } else if (i2 == 2) {
            strValueOf = "BUFFERING";
        } else if (i2 != 3) {
            strValueOf = i2 != 4 ? String.valueOf(i2) : "ENDED";
        } else {
            strValueOf = "READY";
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sbO = js1.o("onPlaybackStateChanged: ", strValueOf, " pos=");
        i iVar = this.a;
        sf3 sf3Var = iVar.p;
        sbO.append(sf3Var != null ? Long.valueOf(sf3Var.k()) : null);
        sbO.append(" dur=");
        sf3 sf3Var2 = iVar.p;
        sbO.append(sf3Var2 != null ? Long.valueOf(sf3Var2.p()) : null);
        MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", sbO.toString(), null, false, 12, null);
        if (i2 == 4) {
            sf3 sf3Var3 = iVar.p;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l(sf3Var3 != null ? sf3Var3.p() : 1L);
            f0 f0Var = iVar.f;
            f0Var.getClass();
            f0Var.k(null, lVar);
            iVar.r = false;
            iVar.v = 0L;
        }
    }

    @Override // defpackage.pu7
    public final void onRenderedFirstFrame() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("onRenderedFirstFrame pos=");
        sf3 sf3Var = this.a.p;
        sb.append(sf3Var != null ? Long.valueOf(sf3Var.k()) : null);
        MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", sb.toString(), null, false, 12, null);
    }

    @Override // defpackage.pu7
    public final void t(PlaybackException playbackException) {
        String str;
        f fVar;
        playbackException.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        i iVar = this.a;
        f0 f0Var = iVar.f;
        StringBuilder sb = new StringBuilder("Exoplayer error (streaming enabled = ");
        boolean z = iVar.b;
        MolocoLogger.error$default(molocoLogger, "SimplifiedExoPlayer", v10.k(sb, z, ')'), playbackException, false, 8, null);
        com.moloco.sdk.acm.recorder.c cVar = iVar.d;
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ExoPlayerError.c());
        dVar.a("error_code", String.valueOf(playbackException.errorCode));
        String errorCodeName = PlaybackException.getErrorCodeName(playbackException.errorCode);
        errorCodeName.getClass();
        dVar.a("error_code_name", errorCodeName);
        f fVar2 = iVar.q;
        dVar.a("has_streaming_error", String.valueOf(fVar2 != null && fVar2.f));
        p pVar = (p) f0Var.getValue();
        if (pVar instanceof m) {
            str = "not_available";
        } else if (pVar instanceof o) {
            str = "preparing";
        } else if (pVar instanceof n) {
            str = RequestParameters.POSITION;
        } else {
            if (!(pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l)) {
                l2c.g();
                return;
            }
            str = "finished";
        }
        dVar.a("playback_progress", str);
        cVar.a(dVar);
        if (z && (fVar = iVar.q) != null && fVar.f) {
            p pVar2 = (p) f0Var.getValue();
            if ((pVar2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l) || (pVar2 instanceof n)) {
                MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", "Ignoring exoplayer streaming error as the user has viewed some of the ad already", null, false, 12, null);
                return;
            } else {
                if (!(pVar2 instanceof o) && !Intrinsics.b(pVar2, m.a)) {
                    l2c.g();
                    return;
                }
                MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", "Exoplayer streaming failed before any playback started, so report that as error", null, false, 12, null);
            }
        }
        iVar.j.j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_EXOPLAYER_VIDEO_LAYER_ERROR);
    }
}
