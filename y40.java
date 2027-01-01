package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y40 implements qb7 {
    public static final y40 a = new y40();
    public static final vk3 b = vk3.a("identifier");
    public static final vk3 c = vk3.a("version");
    public static final vk3 d = vk3.a("displayVersion");
    public static final vk3 e = vk3.a("organization");
    public static final vk3 f = vk3.a("installationUuid");
    public static final vk3 g = vk3.a("developmentPlatform");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f4608h = vk3.a("developmentPlatformVersion");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ku1 ku1Var = (ku1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ((l70) ku1Var).a);
        l70 l70Var = (l70) ku1Var;
        rb7Var.g(c, l70Var.b);
        rb7Var.g(d, l70Var.c);
        rb7Var.g(e, null);
        rb7Var.g(f, l70Var.d);
        rb7Var.g(g, l70Var.e);
        rb7Var.g(f4608h, l70Var.f);
    }
}
