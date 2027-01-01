package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i40 implements qb7 {
    public static final i40 a = new i40();
    public static final vk3 b = vk3.a("clientType");
    public static final vk3 c = vk3.a("androidClientInfo");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        w91 w91Var = (w91) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, w91Var.c());
        rb7Var.g(c, w91Var.b());
    }
}
