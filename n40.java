package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n40 implements qb7 {
    public static final n40 a = new n40();
    public static final vk3 b = vk3.a("eventTimeMs");
    public static final vk3 c = vk3.a("eventCode");
    public static final vk3 d = vk3.a("complianceData");
    public static final vk3 e = vk3.a("eventUptimeMs");
    public static final vk3 f = vk3.a("sourceExtension");
    public static final vk3 g = vk3.a("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f3700h = vk3.a("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f3701i = vk3.a("networkConnectionInfo");
    public static final vk3 j = vk3.a("experimentIds");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ny5 ny5Var = (ny5) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, ny5Var.c());
        rb7Var.g(c, ny5Var.b());
        rb7Var.g(d, ny5Var.a());
        rb7Var.f(e, ny5Var.d());
        rb7Var.g(f, ny5Var.g());
        rb7Var.g(g, ny5Var.h());
        rb7Var.f(f3700h, ny5Var.i());
        rb7Var.g(f3701i, ny5Var.f());
        rb7Var.g(j, ny5Var.e());
    }
}
