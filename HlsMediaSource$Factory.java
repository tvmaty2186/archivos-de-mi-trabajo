package io.bidmachine.media3.exoplayer.hls;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.af0;
import defpackage.b23;
import defpackage.b72;
import defpackage.bk4;
import defpackage.h9c;
import defpackage.hk4;
import defpackage.ib9;
import defpackage.j82;
import defpackage.k05;
import defpackage.m82;
import defpackage.mf9;
import defpackage.nl4;
import defpackage.o52;
import defpackage.o72;
import defpackage.ud6;
import defpackage.ve6;
import defpackage.z12;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class HlsMediaSource$Factory implements ve6 {
    public final h9c a;
    public j82 b;
    public nl4 c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o72 f3208h = new o72();
    public final ib9 e = new ib9(7);
    public final o52 f = m82.o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mf9 f3209i = new mf9(7);
    public final k05 g = new k05(7);
    public final int k = 1;
    public final long l = C.TIME_UNSET;
    public final boolean j = true;
    public boolean d = true;

    public HlsMediaSource$Factory(z12 z12Var) {
        this.a = new h9c(z12Var, 15);
    }

    @Override // defpackage.ve6
    public final void a(boolean z) {
        this.d = z;
    }

    @Override // defpackage.ve6
    public final af0 b(ud6 ud6Var) {
        ud6Var.b.getClass();
        if (this.b == null) {
            j82 j82Var = new j82();
            j82Var.a = new nl4(7);
            this.b = j82Var;
        }
        nl4 nl4Var = this.c;
        if (nl4Var != null) {
            this.b.a = nl4Var;
        }
        j82 j82Var2 = this.b;
        j82Var2.b = this.d;
        List list = ud6Var.b.c;
        boolean zIsEmpty = list.isEmpty();
        hk4 b72Var = this.e;
        if (!zIsEmpty) {
            b72Var = new b72(13, b72Var, list);
        }
        b23 b23VarB = this.f3208h.b(ud6Var);
        this.f.getClass();
        h9c h9cVar = this.a;
        mf9 mf9Var = this.f3209i;
        return new bk4(ud6Var, h9cVar, j82Var2, this.g, b23VarB, mf9Var, new m82(h9cVar, mf9Var, b72Var), this.l, this.j, this.k);
    }

    @Override // defpackage.ve6
    public final void c(nl4 nl4Var) {
        this.c = nl4Var;
    }

    @Override // defpackage.ve6
    public final void d() {
    }
}
