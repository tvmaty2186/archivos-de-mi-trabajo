package defpackage;

import androidx.compose.ui.input.pointer.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e28 extends fp5 {
    @Override // defpackage.fp5
    public final void a() {
        this.d = true;
        h28 h28Var = (h28) this.b;
        h28Var.E().a = this.a;
        h28Var.E().b = true;
    }

    @Override // defpackage.fp5
    public final void b() {
        this.d = false;
        ((h28) this.b).E().b = false;
    }

    public final boolean c() {
        g28 g28VarE = ((h28) this.b).E();
        g28VarE.getClass();
        if (g28VarE instanceof a) {
            return true;
        }
        e28 e28Var = (e28) this.c;
        return e28Var != null ? e28Var.c() : false;
    }
}
