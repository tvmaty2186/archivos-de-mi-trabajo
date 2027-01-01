package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e50 implements qb7 {
    public static final e50 a = new e50();
    public static final vk3 b = vk3.a("threads");
    public static final vk3 c = vk3.a("exception");
    public static final vk3 d = vk3.a("appExitInfo");
    public static final vk3 e = vk3.a("signal");
    public static final vk3 f = vk3.a("binaries");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ru1 ru1Var = (ru1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ru1Var.f());
        rb7Var.g(c, ru1Var.d());
        rb7Var.g(d, ru1Var.b());
        rb7Var.g(e, ru1Var.e());
        rb7Var.g(f, ru1Var.c());
    }
}
