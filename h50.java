package defpackage;

import com.mbridge.msdk.foundation.entity.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h50 implements qb7 {
    public static final h50 a = new h50();
    public static final vk3 b = vk3.a("name");
    public static final vk3 c = vk3.a("importance");
    public static final vk3 d = vk3.a(b.JSON_KEY_FRAME_ADS);

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        qu1 qu1Var = (qu1) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, qu1Var.d());
        rb7Var.d(c, qu1Var.c());
        rb7Var.g(d, qu1Var.b());
    }
}
