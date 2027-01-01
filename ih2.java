package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ih2 {
    public static final jd7 a;
    public static final jd7 b;

    static {
        jd7 jd7Var = d12.f2584h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (jd7Var == null) {
            id7 id7Var = new id7();
            id7Var.a(0L, timeUnit);
            id7Var.d(0L, timeUnit);
            id7Var.f(0L, timeUnit);
            id7Var.j = new lh8();
            jd7 jd7Var2 = new jd7(id7Var);
            d12.f2584h = jd7Var2;
            jd7Var = jd7Var2;
        }
        id7 id7VarB = jd7Var.b();
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        id7VarB.a(5L, timeUnit2);
        id7VarB.f(0L, timeUnit);
        id7VarB.d(0L, TimeUnit.MINUTES);
        jd7 jd7Var3 = new jd7(id7VarB);
        a = jd7Var3;
        id7 id7VarB2 = jd7Var3.b();
        id7VarB2.a(10L, timeUnit2);
        id7VarB2.f(10L, timeUnit2);
        b = new jd7(id7VarB2);
    }
}
