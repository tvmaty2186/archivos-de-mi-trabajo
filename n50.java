package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n50 implements qb7 {
    public static final n50 a = new n50();
    public static final vk3 b = vk3.a("rolloutVariant");
    public static final vk3 c = vk3.a("parameterKey");
    public static final vk3 d = vk3.a("parameterValue");
    public static final vk3 e = vk3.a("templateVersion");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        xu1 xu1Var = (xu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, xu1Var.c());
        rb7Var.g(c, xu1Var.a());
        rb7Var.g(d, xu1Var.b());
        rb7Var.f(e, xu1Var.d());
    }
}
