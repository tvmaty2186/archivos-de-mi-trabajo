package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t40 implements qb7 {
    public static final t40 a = new t40();
    public static final vk3 b = vk3.a("pid");
    public static final vk3 c = vk3.a("processName");
    public static final vk3 d = vk3.a("reasonCode");
    public static final vk3 e = vk3.a("importance");
    public static final vk3 f = vk3.a("pss");
    public static final vk3 g = vk3.a("rss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f4174h = vk3.a("timestamp");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f4175i = vk3.a("traceFile");
    public static final vk3 j = vk3.a("buildIdMappingForArch");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        fu1 fu1Var = (fu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.d(b, fu1Var.d());
        rb7Var.g(c, fu1Var.e());
        rb7Var.d(d, fu1Var.g());
        rb7Var.d(e, fu1Var.c());
        rb7Var.f(f, fu1Var.f());
        rb7Var.f(g, fu1Var.h());
        rb7Var.f(f4174h, fu1Var.i());
        rb7Var.g(f4175i, fu1Var.j());
        rb7Var.g(j, fu1Var.b());
    }
}
