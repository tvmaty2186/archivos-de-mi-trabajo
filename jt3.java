package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jt3 implements cm6, dm6 {
    public final Function1 a;
    public final qb8 b;
    public jt3 c;

    public jt3(Function1 function1, qb8 qb8Var) {
        qb8Var.getClass();
        this.a = function1;
        this.b = qb8Var;
    }

    public final boolean c(j09 j09Var) {
        if (((Boolean) this.a.invoke(j09Var)).booleanValue()) {
            return true;
        }
        jt3 jt3Var = this.c;
        if (jt3Var != null) {
            return jt3Var.c(j09Var);
        }
        return false;
    }

    public final boolean e() {
        jt3 jt3Var = this.c;
        return jt3Var != null && jt3Var.e();
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return this.b;
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        this.c = (jt3) fm6Var.b(this.b);
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
