package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p40 implements qb7 {
    public static final p40 a = new p40();
    public static final vk3 b = vk3.a("networkType");
    public static final vk3 c = vk3.a("mobileSubtype");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        iz6 iz6Var = (iz6) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, iz6Var.c());
        rb7Var.g(c, iz6Var.b());
    }
}
