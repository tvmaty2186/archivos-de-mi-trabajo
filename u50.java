package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u50 implements qb7 {
    public static final u50 a = new u50();
    public static final vk3 b;
    public static final vk3 c;
    public static final vk3 d;
    public static final vk3 e;

    static {
        m10 m10VarJ = m10.j();
        m10VarJ.b = 1;
        b = new vk3("window", v10.o(v10.m(gb8.class, m10VarJ.h())));
        m10 m10VarJ2 = m10.j();
        m10VarJ2.b = 2;
        c = new vk3("logSourceMetrics", v10.o(v10.m(gb8.class, m10VarJ2.h())));
        m10 m10VarJ3 = m10.j();
        m10VarJ3.b = 3;
        d = new vk3("globalMetrics", v10.o(v10.m(gb8.class, m10VarJ3.h())));
        m10 m10VarJ4 = m10.j();
        m10VarJ4.b = 4;
        e = new vk3("appNamespace", v10.o(v10.m(gb8.class, m10VarJ4.h())));
    }

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        z91 z91Var = (z91) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, z91Var.a);
        rb7Var.g(c, z91Var.b);
        rb7Var.g(d, z91Var.c);
        rb7Var.g(e, z91Var.d);
    }
}
