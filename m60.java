package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m60 implements qb7 {
    public static final m60 a = new m60();
    public static final vk3 b = vk3.a("sessionId");
    public static final vk3 c = vk3.a("firstSessionId");
    public static final vk3 d = vk3.a("sessionIndex");
    public static final vk3 e = vk3.a("eventTimestampUs");
    public static final vk3 f = vk3.a("dataCollectionStatus");
    public static final vk3 g = vk3.a("firebaseInstallationId");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f3615h = vk3.a("firebaseAuthenticationToken");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        if9 if9Var = (if9) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, if9Var.a);
        rb7Var.g(c, if9Var.b);
        rb7Var.d(d, if9Var.c);
        rb7Var.f(e, if9Var.d);
        rb7Var.g(f, if9Var.e);
        rb7Var.g(g, if9Var.f);
        rb7Var.g(f3615h, if9Var.g);
    }
}
