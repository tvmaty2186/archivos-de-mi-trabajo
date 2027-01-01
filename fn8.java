package defpackage;

import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fn8 extends wo9 {
    public final Function1 e;
    public int f;

    public fn8(int i2, b bVar, Function1 function1) {
        super(i2, bVar);
        this.e = function1;
        this.f = 1;
    }

    @Override // defpackage.wo9
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
        this.f++;
    }

    @Override // defpackage.wo9
    public final void l() {
        int i2 = this.f - 1;
        this.f = i2;
        if (i2 == 0) {
            a();
        }
    }

    @Override // defpackage.wo9
    public final void n(jv9 jv9Var) {
        Function1 function1 = c.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.wo9
    public final wo9 t(Function1 function1) {
        c.d(this);
        return new ty6(this.b, this.a, c.l(function1, this.e, true), this);
    }

    @Override // defpackage.wo9
    public final void m() {
    }
}
