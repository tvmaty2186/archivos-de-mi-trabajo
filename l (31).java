package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import defpackage.abc;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dk9;
import defpackage.e94;
import defpackage.gn8;
import defpackage.gr3;
import defpackage.jo1;
import defpackage.n41;
import defpackage.uq1;
import defpackage.xh5;
import defpackage.xj6;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.a0;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements k {
    public final k a;
    public final uq1 b;
    public final b0 c;
    public final f0 d;

    public l(k kVar, q qVar) {
        gr3 gr3VarD;
        qVar.getClass();
        this.a = kVar;
        uq1 uq1VarC = abc.c();
        this.b = uq1VarC;
        View viewC = kVar.c();
        gn8 gn8VarU = kotlinx.coroutines.flow.e.u((viewC == null || (gr3VarD = d0.d(new n41(new T$b(viewC, (r) qVar, null)))) == null) ? new jo1(Boolean.FALSE, 1) : gr3VarD, uq1VarC, dk9.a, Boolean.FALSE);
        b0 b0VarD = e94.d(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this.c = b0VarD;
        this.d = abc.d(e.a((e) kVar.isPlaying().getValue(), ((Boolean) gn8VarU.a.getValue()).booleanValue()));
        kotlinx.coroutines.flow.e.o(new a0(gn8VarU, b0VarD, new h.a(this, null)), uq1VarC);
        kotlinx.coroutines.flow.e.o(new bs3(new a0(kVar.isPlaying(), gn8VarU, new h.b(null)), new h.c(this, null), 1), uq1VarC);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void a(String str) {
        this.a.a(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 b() {
        return this.a.b();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final View c() {
        return this.a.c();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        Sequence sequenceU;
        uq1 uq1Var = this.b;
        xh5 xh5Var = (xh5) uq1Var.a.get(xj6.f4567h);
        if (xh5Var != null && (sequenceU = xh5Var.U()) != null) {
            Iterator it = sequenceU.iterator();
            while (it.hasNext()) {
                ((xh5) it.next()).h(null);
            }
        }
        abc.m(uq1Var, null);
        this.a.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final Object e(Continuation continuation) {
        return this.a.e(continuation);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 f() {
        return this.a.f();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final cv9 isPlaying() {
        return this.d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void pause() {
        this.c.e(Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void play() {
        this.c.e(Boolean.TRUE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void seekTo(long j) {
        this.a.seekTo(j);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k
    public final void b(boolean z) {
        this.a.b(z);
    }
}
