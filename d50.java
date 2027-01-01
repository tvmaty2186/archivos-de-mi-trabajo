package defpackage;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d50 implements qb7 {
    public static final d50 a = new d50();
    public static final vk3 b = vk3.a("baseAddress");
    public static final vk3 c = vk3.a(TJAdUnitConstants.String.SIZE);
    public static final vk3 d = vk3.a("name");
    public static final vk3 e = vk3.a("uuid");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        mu1 mu1Var = (mu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, mu1Var.b());
        rb7Var.f(c, mu1Var.d());
        rb7Var.g(d, mu1Var.c());
        rb7Var.g(e, mu1Var.e());
    }
}
