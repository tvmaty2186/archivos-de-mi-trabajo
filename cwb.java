package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class cwb extends tl1 {
    public final af0 k;

    public cwb(af0 af0Var) {
        this.k = af0Var;
    }

    public void A() {
        x(null, this.k);
    }

    @Override // defpackage.af0
    public final lda g() {
        return this.k.g();
    }

    @Override // defpackage.af0
    public final ud6 h() {
        return this.k.h();
    }

    @Override // defpackage.af0
    public final boolean i() {
        return this.k.i();
    }

    @Override // defpackage.af0
    public final void l(m62 m62Var) {
        this.j = m62Var;
        this.f4210i = jya.o(null);
        A();
    }

    @Override // defpackage.af0
    public void s(ud6 ud6Var) {
        this.k.s(ud6Var);
    }

    @Override // defpackage.tl1
    public final xe6 t(Object obj, xe6 xe6Var) {
        return y(xe6Var);
    }

    @Override // defpackage.tl1
    public final long u(Object obj, long j) {
        return j;
    }

    @Override // defpackage.tl1
    public final int v(Object obj, int i2) {
        return i2;
    }

    @Override // defpackage.tl1
    public final void w(Object obj, af0 af0Var, lda ldaVar) {
        z(ldaVar);
    }

    public abstract void z(lda ldaVar);

    public xe6 y(xe6 xe6Var) {
        return xe6Var;
    }
}
