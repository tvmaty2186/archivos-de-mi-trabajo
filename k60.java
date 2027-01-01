package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k60 implements qb7 {
    public static final k60 a = new k60();
    public static final vk3 b = vk3.a("processName");
    public static final vk3 c = vk3.a("pid");
    public static final vk3 d = vk3.a("importance");
    public static final vk3 e = vk3.a("defaultProcess");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        n78 n78Var = (n78) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, n78Var.a);
        rb7Var.d(c, n78Var.b);
        rb7Var.d(d, n78Var.c);
        rb7Var.c(e, n78Var.d);
    }
}
