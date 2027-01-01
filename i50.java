package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i50 implements qb7 {
    public static final i50 a = new i50();
    public static final vk3 b = vk3.a("pc");
    public static final vk3 c = vk3.a("symbol");
    public static final vk3 d = vk3.a("file");
    public static final vk3 e = vk3.a("offset");
    public static final vk3 f = vk3.a("importance");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        pu1 pu1Var = (pu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, pu1Var.e());
        rb7Var.g(c, pu1Var.f());
        rb7Var.g(d, pu1Var.b());
        rb7Var.f(e, pu1Var.d());
        rb7Var.d(f, pu1Var.c());
    }
}
