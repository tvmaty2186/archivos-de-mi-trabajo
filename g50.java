package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g50 implements qb7 {
    public static final g50 a = new g50();
    public static final vk3 b = vk3.a("name");
    public static final vk3 c = vk3.a("code");
    public static final vk3 d = vk3.a("address");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ou1 ou1Var = (ou1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ou1Var.d());
        rb7Var.g(c, ou1Var.c());
        rb7Var.f(d, ou1Var.b());
    }
}
