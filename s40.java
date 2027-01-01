package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s40 implements qb7 {
    public static final s40 a = new s40();
    public static final vk3 b = vk3.a("arch");
    public static final vk3 c = vk3.a("libraryName");
    public static final vk3 d = vk3.a("buildId");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        eu1 eu1Var = (eu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, eu1Var.b());
        rb7Var.g(c, eu1Var.d());
        rb7Var.g(d, eu1Var.c());
    }
}
