package io.bidmachine.media3.exoplayer.dash;

import defpackage.af0;
import defpackage.c02;
import defpackage.j02;
import defpackage.j72;
import defpackage.j82;
import defpackage.k05;
import defpackage.mf9;
import defpackage.nl4;
import defpackage.o72;
import defpackage.ud6;
import defpackage.ve6;
import defpackage.wj1;
import defpackage.z12;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class DashMediaSource$Factory implements ve6 {
    public final wj1 a;
    public final z12 b;
    public final o72 c;
    public final k05 d;
    public final mf9 e;
    public final long f;
    public final long g;

    public DashMediaSource$Factory(z12 z12Var) {
        wj1 wj1Var = new wj1(z12Var);
        this.a = wj1Var;
        this.b = z12Var;
        this.c = new o72();
        this.e = new mf9(7);
        this.f = 30000L;
        this.g = 5000000L;
        this.d = new k05(7);
        ((j82) wj1Var.d).b = true;
    }

    @Override // defpackage.ve6
    public final void a(boolean z) {
        ((j82) this.a.d).b = z;
    }

    @Override // defpackage.ve6
    public final af0 b(ud6 ud6Var) {
        ud6Var.b.getClass();
        c02 c02Var = new c02();
        List list = ud6Var.b.c;
        return new j02(ud6Var, this.b, !list.isEmpty() ? new j72(14, c02Var, list) : c02Var, this.a, this.d, this.c.b(ud6Var), this.e, this.f, this.g);
    }

    @Override // defpackage.ve6
    public final void c(nl4 nl4Var) {
        j82 j82Var = (j82) this.a.d;
        j82Var.getClass();
        j82Var.a = nl4Var;
    }

    @Override // defpackage.ve6
    public final void d() {
        ((j82) this.a.d).getClass();
    }
}
