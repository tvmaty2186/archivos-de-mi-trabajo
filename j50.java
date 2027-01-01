package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j50 implements qb7 {
    public static final j50 a = new j50();
    public static final vk3 b = vk3.a("processName");
    public static final vk3 c = vk3.a("pid");
    public static final vk3 d = vk3.a("importance");
    public static final vk3 e = vk3.a("defaultProcess");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        su1 su1Var = (su1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ((f80) su1Var).a);
        f80 f80Var = (f80) su1Var;
        rb7Var.d(c, f80Var.b);
        rb7Var.d(d, f80Var.c);
        rb7Var.c(e, f80Var.d);
    }
}
