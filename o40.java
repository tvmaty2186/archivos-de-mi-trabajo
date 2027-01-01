package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o40 implements qb7 {
    public static final o40 a = new o40();
    public static final vk3 b = vk3.a("requestTimeMs");
    public static final vk3 c = vk3.a("requestUptimeMs");
    public static final vk3 d = vk3.a("clientInfo");
    public static final vk3 e = vk3.a("logSource");
    public static final vk3 f = vk3.a("logSourceName");
    public static final vk3 g = vk3.a("logEvent");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f3778h = vk3.a("qosTier");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        qy5 qy5Var = (qy5) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, qy5Var.g());
        rb7Var.f(c, qy5Var.h());
        rb7Var.g(d, qy5Var.b());
        rb7Var.g(e, qy5Var.d());
        rb7Var.g(f, qy5Var.e());
        rb7Var.g(g, qy5Var.c());
        rb7Var.g(f3778h, qy5Var.f());
    }
}
