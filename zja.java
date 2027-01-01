package defpackage;

import androidx.compose.runtime.snapshots.a;
import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zja extends wo9 {
    public final wo9 e;
    public final boolean f;
    public final Function1 g;

    public zja(wo9 wo9Var, Function1 function1, boolean z) {
        Function1 function1F;
        super(0, b.e);
        this.e = wo9Var;
        this.f = z;
        this.g = c.l(function1, (wo9Var == null || (function1F = wo9Var.f()) == null) ? ((a) c.j.get()).e : function1F, false);
        gf8.r();
    }

    @Override // defpackage.wo9
    public final void c() {
        wo9 wo9Var;
        this.c = true;
        if (!this.f || (wo9Var = this.e) == null) {
            return;
        }
        wo9Var.c();
    }

    @Override // defpackage.wo9
    public final int d() {
        return u().d();
    }

    @Override // defpackage.wo9
    public final b e() {
        return u().e();
    }

    @Override // defpackage.wo9
    public final Function1 f() {
        return this.g;
    }

    @Override // defpackage.wo9
    public final boolean g() {
        return u().g();
    }

    @Override // defpackage.wo9
    public final Function1 i() {
        return null;
    }

    @Override // defpackage.wo9
    public final void k() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.wo9
    public final void l() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.wo9
    public final void m() {
        u().m();
    }

    @Override // defpackage.wo9
    public final void n(jv9 jv9Var) {
        u().n(jv9Var);
    }

    @Override // defpackage.wo9
    public final wo9 t(Function1 function1) {
        return c.h(u().t(null), c.l(function1, this.g, true), true);
    }

    public final wo9 u() {
        wo9 wo9Var = this.e;
        return wo9Var == null ? (wo9) c.j.get() : wo9Var;
    }
}
