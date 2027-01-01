package defpackage;

import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b50 implements qb7 {
    public static final b50 a = new b50();
    public static final vk3 b = vk3.a("generator");
    public static final vk3 c = vk3.a("identifier");
    public static final vk3 d = vk3.a("appQualitySessionId");
    public static final vk3 e = vk3.a("startedAt");
    public static final vk3 f = vk3.a("endedAt");
    public static final vk3 g = vk3.a("crashed");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f316h = vk3.a(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f317i = vk3.a("user");
    public static final vk3 j = vk3.a("os");
    public static final vk3 k = vk3.a("device");
    public static final vk3 l = vk3.a("events");
    public static final vk3 m = vk3.a("generatorType");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        cv1 cv1Var = (cv1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ((k70) cv1Var).a);
        k70 k70Var = (k70) cv1Var;
        rb7Var.g(c, k70Var.b.getBytes(dv1.a));
        rb7Var.g(d, k70Var.c);
        rb7Var.f(e, k70Var.d);
        rb7Var.g(f, k70Var.e);
        rb7Var.c(g, k70Var.f);
        rb7Var.g(f316h, k70Var.g);
        rb7Var.g(f317i, k70Var.f3460h);
        rb7Var.g(j, k70Var.f3461i);
        rb7Var.g(k, k70Var.j);
        rb7Var.g(l, k70Var.k);
        rb7Var.d(m, k70Var.l);
    }
}
