package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sr0 extends yc2 {
    public final og0 c;
    public final /* synthetic */ uba d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr0(uba ubaVar, jd0 jd0Var, og0 og0Var) {
        super(jd0Var);
        this.d = ubaVar;
        this.c = og0Var;
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void f(Throwable th) {
        ((fca) this.d.c).b(this.b, this.c);
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        o83 o83Var = (o83) obj;
        og0 og0Var = this.c;
        ut4 ut4Var = og0Var.a;
        boolean zA = jd0.a(i2);
        boolean zD = d94.D(o83Var, ut4Var.f4322h);
        jd0 jd0Var = this.b;
        if (o83Var != null && zD) {
            if (zA && zD) {
                jd0Var.g(i2, o83Var);
            } else {
                jd0Var.g(i2 & (-2), o83Var);
            }
        }
        if (!zA || zD || ut4Var.a()) {
            return;
        }
        o83.b(o83Var);
        ((fca) this.d.c).b(jd0Var, og0Var);
    }
}
