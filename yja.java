package defpackage;

import androidx.compose.runtime.snapshots.a;
import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yja extends xr6 {
    public final xr6 o;
    public final boolean p;
    public final boolean q;
    public Function1 r;
    public Function1 s;
    public final long t;

    public yja(xr6 xr6Var, Function1 function1, Function1 function2, boolean z, boolean z2) {
        Function1 function1I;
        Function1 function1F;
        super(0, b.e, c.l(function1, (xr6Var == null || (function1F = xr6Var.f()) == null) ? ((a) c.j.get()).e : function1F, z), c.b(function2, (xr6Var == null || (function1I = xr6Var.i()) == null) ? ((a) c.j.get()).f : function1I));
        this.o = xr6Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = gf8.r();
    }

    @Override // defpackage.xr6
    public final void A(ur6 ur6Var) {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6
    public final xr6 B(Function1 function1, Function1 function2) {
        Function1 function1L = c.l(function1, this.r, true);
        Function1 function1B = c.b(function2, this.s);
        return !this.p ? new yja(C().B(null, function1B), function1L, function1B, false, true) : C().B(function1L, function1B);
    }

    public final xr6 C() {
        xr6 xr6Var = this.o;
        return xr6Var == null ? (xr6) c.j.get() : xr6Var;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void c() {
        xr6 xr6Var;
        this.c = true;
        if (!this.q || (xr6Var = this.o) == null) {
            return;
        }
        xr6Var.c();
    }

    @Override // defpackage.wo9
    public final int d() {
        return C().d();
    }

    @Override // defpackage.wo9
    public final b e() {
        return C().e();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final Function1 f() {
        return this.r;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final boolean g() {
        return C().g();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final int h() {
        return C().h();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final Function1 i() {
        return this.s;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void k() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void l() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void m() {
        C().m();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void n(jv9 jv9Var) {
        C().n(jv9Var);
    }

    @Override // defpackage.wo9
    public final void q(int i2) {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.wo9
    public final void r(b bVar) {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void s(int i2) {
        C().s(i2);
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final wo9 t(Function1 function1) {
        Function1 function1L = c.l(function1, this.r, true);
        return !this.p ? c.h(C().t(null), function1L, true) : C().t(function1L);
    }

    @Override // defpackage.xr6
    public final lb0 v() {
        return C().v();
    }

    @Override // defpackage.xr6
    public final ur6 w() {
        return C().w();
    }

    @Override // defpackage.xr6
    /* JADX INFO: renamed from: x */
    public final Function1 f() {
        return this.r;
    }
}
