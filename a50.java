package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a50 implements qb7 {
    public static final a50 a = new a50();
    public static final vk3 b = vk3.a("arch");
    public static final vk3 c = vk3.a("model");
    public static final vk3 d = vk3.a("cores");
    public static final vk3 e = vk3.a("ram");
    public static final vk3 f = vk3.a("diskSpace");
    public static final vk3 g = vk3.a("simulator");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f28h = vk3.a("state");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f29i = vk3.a("manufacturer");
    public static final vk3 j = vk3.a("modelClass");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        lu1 lu1Var = (lu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.d(b, ((o70) lu1Var).a);
        o70 o70Var = (o70) lu1Var;
        rb7Var.g(c, o70Var.b);
        rb7Var.d(d, o70Var.c);
        rb7Var.f(e, o70Var.d);
        rb7Var.f(f, o70Var.e);
        rb7Var.c(g, o70Var.f);
        rb7Var.d(f28h, o70Var.g);
        rb7Var.g(f29i, o70Var.f3779h);
        rb7Var.g(j, o70Var.f3780i);
    }
}
