package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class hl1 extends eg0 {
    public final fj5 c;
    public int d;

    public hl1(m10 m10Var, fj5 fj5Var) {
        super(m10Var);
        this.c = fj5Var;
    }

    @Override // defpackage.eg0
    public final void A() {
        this.d--;
    }

    @Override // defpackage.eg0
    public final void l() {
        this.a = true;
        this.d++;
    }

    @Override // defpackage.eg0
    public final void n() {
        this.a = false;
        ((m10) this.b).z("\n");
        int i2 = this.d;
        for (int i3 = 0; i3 < i2; i3++) {
            u(this.c.a.g);
        }
    }

    @Override // defpackage.eg0
    public final void o() {
        if (this.a) {
            this.a = false;
        } else {
            n();
        }
    }

    @Override // defpackage.eg0
    public final void z() {
        q(' ');
    }
}
