package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x50 implements qb7 {
    public static final x50 a = new x50();
    public static final vk3 b;
    public static final vk3 c;

    static {
        m10 m10VarJ = m10.j();
        m10VarJ.b = 1;
        b = new vk3("logSource", v10.o(v10.m(gb8.class, m10VarJ.h())));
        m10 m10VarJ2 = m10.j();
        m10VarJ2.b = 2;
        c = new vk3("logEventDropped", v10.o(v10.m(gb8.class, m10VarJ2.h())));
    }

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ry5 ry5Var = (ry5) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ry5Var.a);
        rb7Var.g(c, ry5Var.b);
    }
}
