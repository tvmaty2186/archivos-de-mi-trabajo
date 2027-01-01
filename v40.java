package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v40 implements qb7 {
    public static final v40 a = new v40();
    public static final vk3 b = vk3.a("sdkVersion");
    public static final vk3 c = vk3.a("gmpAppId");
    public static final vk3 d = vk3.a("platform");
    public static final vk3 e = vk3.a("installationUuid");
    public static final vk3 f = vk3.a("firebaseInstallationId");
    public static final vk3 g = vk3.a("firebaseAuthenticationToken");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f4348h = vk3.a("appQualitySessionId");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f4349i = vk3.a("buildVersion");
    public static final vk3 j = vk3.a("displayVersion");
    public static final vk3 k = vk3.a("session");
    public static final vk3 l = vk3.a("ndkPayload");
    public static final vk3 m = vk3.a("appExitInfo");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        dv1 dv1Var = (dv1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ((a70) dv1Var).b);
        a70 a70Var = (a70) dv1Var;
        rb7Var.g(c, a70Var.c);
        rb7Var.d(d, a70Var.d);
        rb7Var.g(e, a70Var.e);
        rb7Var.g(f, a70Var.f);
        rb7Var.g(g, a70Var.g);
        rb7Var.g(f4348h, a70Var.f34h);
        rb7Var.g(f4349i, a70Var.f35i);
        rb7Var.g(j, a70Var.j);
        rb7Var.g(k, a70Var.k);
        rb7Var.g(l, a70Var.l);
        rb7Var.g(m, a70Var.m);
    }
}
