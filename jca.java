package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jca extends yc2 {
    public final og0 c;
    public final int d;
    public final dw8 e;
    public final /* synthetic */ eg f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jca(eg egVar, jd0 jd0Var, og0 og0Var, int i2) {
        super(jd0Var);
        this.f = egVar;
        this.c = og0Var;
        this.d = i2;
        this.e = og0Var.a.f4322h;
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void f(Throwable th) {
        int i2 = this.d + 1;
        og0 og0Var = this.c;
        eg egVar = this.f;
        jd0 jd0Var = this.b;
        if (egVar.c(i2, jd0Var, og0Var)) {
            return;
        }
        jd0Var.e(th);
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        o83 o83Var = (o83) obj;
        jd0 jd0Var = this.b;
        if (o83Var != null && (jd0.b(i2) || d94.D(o83Var, this.e))) {
            jd0Var.g(i2, o83Var);
            return;
        }
        if (jd0.a(i2)) {
            o83.b(o83Var);
            if (this.f.c(this.d + 1, jd0Var, this.c)) {
                return;
            }
            jd0Var.g(1, null);
        }
    }
}
