package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class du1 implements bu1 {
    public static final fi4 c = new fi4(18);
    public final hh7 a;
    public final AtomicReference b = new AtomicReference(null);

    public du1(hh7 hh7Var) {
        this.a = hh7Var;
        hh7Var.a(new zc(this, 23));
    }

    @Override // defpackage.bu1
    public final fx6 a(String str) {
        bu1 bu1Var = (bu1) this.b.get();
        return bu1Var == null ? c : bu1Var.a(str);
    }

    @Override // defpackage.bu1
    public final boolean b() {
        bu1 bu1Var = (bu1) this.b.get();
        return bu1Var != null && bu1Var.b();
    }

    @Override // defpackage.bu1
    public final void c(String str, long j, s90 s90Var) {
        this.a.a(new cu1(str, j, s90Var));
    }

    @Override // defpackage.bu1
    public final boolean d(String str) {
        bu1 bu1Var = (bu1) this.b.get();
        return bu1Var != null && bu1Var.d(str);
    }
}
