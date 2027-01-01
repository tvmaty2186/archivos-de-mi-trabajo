package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e60 implements qb7 {
    public static final e60 a = new e60();
    public static final vk3 b = vk3.a("rolloutId");
    public static final vk3 c = vk3.a("parameterKey");
    public static final vk3 d = vk3.a("parameterValue");
    public static final vk3 e = vk3.a("variantId");
    public static final vk3 f = vk3.a("templateVersion");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        nz8 nz8Var = (nz8) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ((o90) nz8Var).b);
        o90 o90Var = (o90) nz8Var;
        rb7Var.g(c, o90Var.c);
        rb7Var.g(d, o90Var.d);
        rb7Var.g(e, o90Var.e);
        rb7Var.f(f, o90Var.f);
    }
}
