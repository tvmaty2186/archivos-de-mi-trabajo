package defpackage;

import androidx.compose.ui.focus.d;
import androidx.compose.ui.focus.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class du3 implements cm6, dm6 {
    public du3 a;
    public final es6 b;

    public du3(bu3 bu3Var) {
        bu3Var.getClass();
        this.b = new es6(new d[16]);
        bu3Var.a.b(this);
    }

    public final void c(d dVar) {
        this.b.b(dVar);
        du3 du3Var = this.a;
        if (du3Var != null) {
            du3Var.c(dVar);
        }
    }

    public final void e(es6 es6Var) {
        es6 es6Var2 = this.b;
        es6Var2.c(es6Var2.c, es6Var);
        du3 du3Var = this.a;
        if (du3Var != null) {
            du3Var.e(es6Var);
        }
    }

    public final void f(d dVar) {
        this.b.k(dVar);
        du3 du3Var = this.a;
        if (du3Var != null) {
            du3Var.f(dVar);
        }
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return g.a;
    }

    public final void h(es6 es6Var) {
        this.b.l(es6Var);
        du3 du3Var = this.a;
        if (du3Var != null) {
            du3Var.h(es6Var);
        }
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        du3 du3Var = (du3) fm6Var.b(g.a);
        if (Intrinsics.b(du3Var, this.a)) {
            return;
        }
        du3 du3Var2 = this.a;
        es6 es6Var = this.b;
        if (du3Var2 != null) {
            du3Var2.h(es6Var);
        }
        if (du3Var != null) {
            du3Var.e(es6Var);
        }
        this.a = du3Var;
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
