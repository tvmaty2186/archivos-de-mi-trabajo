package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d60 implements qb7 {
    public static final d60 a = new d60();
    public static final vk3 b;
    public static final vk3 c;

    static {
        m10 m10VarJ = m10.j();
        m10VarJ.b = 1;
        b = new vk3("startMs", v10.o(v10.m(gb8.class, m10VarJ.h())));
        m10 m10VarJ2 = m10.j();
        m10VarJ2.b = 2;
        c = new vk3("endMs", v10.o(v10.m(gb8.class, m10VarJ2.h())));
    }

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        bda bdaVar = (bda) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, bdaVar.a);
        rb7Var.f(c, bdaVar.b);
    }
}
