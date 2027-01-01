package defpackage;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k50 implements qb7 {
    public static final k50 a = new k50();
    public static final vk3 b = vk3.a("batteryLevel");
    public static final vk3 c = vk3.a("batteryVelocity");
    public static final vk3 d = vk3.a("proximityOn");
    public static final vk3 e = vk3.a(TJAdUnitConstants.String.ORIENTATION);
    public static final vk3 f = vk3.a("ramUsed");
    public static final vk3 g = vk3.a("diskUsed");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        uu1 uu1Var = (uu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, uu1Var.b());
        rb7Var.d(c, uu1Var.c());
        rb7Var.c(d, uu1Var.g());
        rb7Var.d(e, uu1Var.e());
        rb7Var.f(f, uu1Var.f());
        rb7Var.f(g, uu1Var.d());
    }
}
