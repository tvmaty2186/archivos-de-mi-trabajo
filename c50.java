package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c50 implements qb7 {
    public static final c50 a = new c50();
    public static final vk3 b = vk3.a("execution");
    public static final vk3 c = vk3.a("customAttributes");
    public static final vk3 d = vk3.a("internalKeys");
    public static final vk3 e = vk3.a("background");
    public static final vk3 f = vk3.a("currentProcessDetails");
    public static final vk3 g = vk3.a("appProcessDetails");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f406h = vk3.a("uiOrientation");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        tu1 tu1Var = (tu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, tu1Var.f());
        rb7Var.g(c, tu1Var.e());
        rb7Var.g(d, tu1Var.g());
        rb7Var.g(e, tu1Var.c());
        rb7Var.g(f, tu1Var.d());
        rb7Var.g(g, tu1Var.b());
        rb7Var.d(f406h, tu1Var.h());
    }
}
