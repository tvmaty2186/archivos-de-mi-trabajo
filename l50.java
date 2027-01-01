package defpackage;

import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l50 implements qb7 {
    public static final l50 a = new l50();
    public static final vk3 b = vk3.a("timestamp");
    public static final vk3 c = vk3.a("type");
    public static final vk3 d = vk3.a(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
    public static final vk3 e = vk3.a("device");
    public static final vk3 f = vk3.a("log");
    public static final vk3 g = vk3.a("rollouts");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        zu1 zu1Var = (zu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.f(b, zu1Var.f());
        rb7Var.g(c, zu1Var.g());
        rb7Var.g(d, zu1Var.b());
        rb7Var.g(e, zu1Var.c());
        rb7Var.g(f, zu1Var.d());
        rb7Var.g(g, zu1Var.e());
    }
}
