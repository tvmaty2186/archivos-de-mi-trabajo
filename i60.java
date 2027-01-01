package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i60 implements qb7 {
    public static final i60 a = new i60();
    public static final vk3 b = vk3.a("appId");
    public static final vk3 c = vk3.a("deviceModel");
    public static final vk3 d = vk3.a("sessionSdkVersion");
    public static final vk3 e = vk3.a("osVersion");
    public static final vk3 f = vk3.a("logEnvironment");
    public static final vk3 g = vk3.a("androidAppInfo");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        kx kxVar = (kx) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, kxVar.a);
        rb7Var.g(c, Build.MODEL);
        rb7Var.g(d, "2.0.8");
        rb7Var.g(e, Build.VERSION.RELEASE);
        rb7Var.g(f, kxVar.b);
        rb7Var.g(g, kxVar.c);
    }
}
