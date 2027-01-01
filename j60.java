package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j60 implements qb7 {
    public static final j60 a = new j60();
    public static final vk3 b = vk3.a("performance");
    public static final vk3 c = vk3.a("crashlytics");
    public static final vk3 d = vk3.a("sessionSamplingRate");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        e12 e12Var = (e12) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, e12Var.a);
        rb7Var.g(c, e12Var.b);
        rb7Var.e(d, e12Var.c);
    }
}
