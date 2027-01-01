package defpackage;

import com.mbridge.msdk.foundation.entity.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f50 implements qb7 {
    public static final f50 a = new f50();
    public static final vk3 b = vk3.a("type");
    public static final vk3 c = vk3.a("reason");
    public static final vk3 d = vk3.a(b.JSON_KEY_FRAME_ADS);
    public static final vk3 e = vk3.a("causedBy");
    public static final vk3 f = vk3.a("overflowCount");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        nu1 nu1Var = (nu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, nu1Var.f());
        rb7Var.g(c, nu1Var.e());
        rb7Var.g(d, nu1Var.c());
        rb7Var.g(e, nu1Var.b());
        rb7Var.d(f, nu1Var.d());
    }
}
