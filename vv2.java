package defpackage;

import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vv2 implements l2a {
    public final t57 a;
    public final dy0 b;
    public final x72 c;
    public final t57 d;
    public final mv2 e;
    public final mv2 f;
    public final Lazy g;

    public vv2(t57 t57Var, jt4 jt4Var) {
        dy0 dy0Var = jt4Var.m;
        x72 x72Var = jt4Var.g;
        t57 t57Var2 = jt4Var.f3422h;
        mv2 mv2Var = jt4Var.j;
        mv2 mv2Var2 = jt4Var.s;
        dy0Var.getClass();
        x72Var.getClass();
        t57Var2.getClass();
        mv2Var.getClass();
        mv2Var2.getClass();
        this.a = t57Var;
        this.b = dy0Var;
        this.c = x72Var;
        this.d = t57Var2;
        this.e = mv2Var;
        this.f = mv2Var2;
        this.g = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new sv2(this, 0));
    }

    @Override // defpackage.l2a
    public final Object get() {
        return (uv2) this.g.getValue();
    }
}
