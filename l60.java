package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l60 implements qb7 {
    public static final l60 a = new l60();
    public static final vk3 b = vk3.a("eventType");
    public static final vk3 c = vk3.a("sessionData");
    public static final vk3 d = vk3.a("applicationInfo");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        ef9 ef9Var = (ef9) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, ef9Var.a);
        rb7Var.g(c, ef9Var.b);
        rb7Var.g(d, ef9Var.c);
    }
}
