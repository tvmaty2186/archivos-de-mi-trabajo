package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q50 implements qb7 {
    public static final q50 a = new q50();
    public static final vk3 b = vk3.a("platform");
    public static final vk3 c = vk3.a("version");
    public static final vk3 d = vk3.a("buildVersion");
    public static final vk3 e = vk3.a("jailbroken");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        av1 av1Var = (av1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.d(b, ((p80) av1Var).a);
        p80 p80Var = (p80) av1Var;
        rb7Var.g(c, p80Var.b);
        rb7Var.g(d, p80Var.c);
        rb7Var.c(e, p80Var.d);
    }
}
