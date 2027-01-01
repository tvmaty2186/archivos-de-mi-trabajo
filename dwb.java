package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dwb extends ul1 {
    public final bf0 k;

    public dwb(bf0 bf0Var) {
        this.k = bf0Var;
    }

    @Override // defpackage.bf0
    public final kda f() {
        return this.k.f();
    }

    @Override // defpackage.bf0
    public final td6 g() {
        return this.k.g();
    }

    @Override // defpackage.bf0
    public final boolean h() {
        return this.k.h();
    }

    @Override // defpackage.bf0
    public final void k(n62 n62Var) {
        this.j = n62Var;
        this.f4301i = iya.j(null);
        y();
    }

    @Override // defpackage.ul1
    public final ye6 r(Object obj, ye6 ye6Var) {
        return w(ye6Var);
    }

    @Override // defpackage.ul1
    public final long s(Object obj, long j) {
        return j;
    }

    @Override // defpackage.ul1
    public final int t(Object obj, int i2) {
        return i2;
    }

    @Override // defpackage.ul1
    public final void u(Object obj, bf0 bf0Var, kda kdaVar) {
        x(kdaVar);
    }

    public abstract void x(kda kdaVar);

    public void y() {
        v(null, this.k);
    }

    public ye6 w(ye6 ye6Var) {
        return ye6Var;
    }
}
