package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c;
import defpackage.abc;
import defpackage.cv9;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.mc2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yt9;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h {
    public final com.moloco.sdk.internal.ortb.model.z a;
    public final ws1 b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m c;
    public final l0 d;
    public final boolean e;
    public final com.moloco.sdk.acm.recorder.b f;
    public com.moloco.sdk.internal.n0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gn8 f1745i;
    public yt9 j;
    public com.moloco.sdk.acm.i k;
    public String l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.DECLoaderImpl", f = "DECLoader.kt", i = {0, 0, 0, 0}, l = {31}, m = "load", n = {"this", "decToLoad", "mtid", "appIconUri"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public final class a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ l0 f;
        public int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0 l0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return this.f.a(null, null, this);
        }
    }

    public n(com.moloco.sdk.internal.ortb.model.z zVar, uq1 uq1Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m mVar, l0 l0Var, boolean z, com.moloco.sdk.acm.recorder.b bVar) {
        zVar.getClass();
        uq1Var.getClass();
        this.a = zVar;
        this.b = uq1Var;
        this.c = mVar;
        this.d = l0Var;
        this.e = z;
        this.f = bVar;
        this.g = new com.moloco.sdk.internal.l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_INCOMPLETE_ERROR);
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.f1744h = f0VarD;
        this.f1745i = new gn8(f0VarD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(n nVar, mc2 mc2Var, g gVar, c cVar) {
        nVar.getClass();
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoad", "Vast AD failed to load: " + cVar, null, false, 12, null);
        ((kotlinx.coroutines.d) mc2Var).h(null);
        nVar.g = new com.moloco.sdk.internal.l0(cVar);
        if (gVar != null) {
            gVar.a(cVar);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        yt9 yt9Var = this.j;
        ws1 ws1Var = this.b;
        if (this.e) {
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.j = ki1.C(ws1Var, null, null, new M$c(this, gVar, j, null), 3);
        } else {
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.j = ki1.C(ws1Var, null, null, new M$b(this, gVar, j, null), 3);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.f1745i;
    }
}
