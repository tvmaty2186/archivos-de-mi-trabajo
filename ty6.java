package defpackage;

import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ty6 extends wo9 {
    public final Function1 e;
    public final wo9 f;

    public ty6(int i2, b bVar, Function1 function1, wo9 wo9Var) {
        super(i2, bVar);
        this.e = function1;
        this.f = wo9Var;
        wo9Var.k();
    }

    @Override // defpackage.wo9
    public final void c() {
        if (this.c) {
            return;
        }
        int i2 = this.b;
        wo9 wo9Var = this.f;
        if (i2 != wo9Var.d()) {
            a();
        }
        wo9Var.l();
        super.c();
    }

    @Override // defpackage.wo9
    public final Function1 f() {
        return this.e;
    }

    @Override // defpackage.wo9
    public final boolean g() {
        return true;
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
    public final void n(jv9 jv9Var) {
        Function1 function1 = c.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.wo9
    public final wo9 t(Function1 function1) {
        return new ty6(this.b, this.a, c.l(function1, this.e, true), this.f);
    }

    @Override // defpackage.wo9
    public final void m() {
    }
}
