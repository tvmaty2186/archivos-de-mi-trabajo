package defpackage;

import com.applovin.sdk.AppLovinEventTypes;
import com.appsflyer.AdRevenueScheme;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g40 implements qb7 {
    public static final g40 a = new g40();
    public static final vk3 b = vk3.a("sdkVersion");
    public static final vk3 c = vk3.a("model");
    public static final vk3 d = vk3.a("hardware");
    public static final vk3 e = vk3.a("device");
    public static final vk3 f = vk3.a(AppLovinEventTypes.USER_VIEWED_PRODUCT);
    public static final vk3 g = vk3.a("osBuild");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f2827h = vk3.a("manufacturer");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vk3 f2828i = vk3.a("fingerprint");
    public static final vk3 j = vk3.a("locale");
    public static final vk3 k = vk3.a(AdRevenueScheme.COUNTRY);
    public static final vk3 l = vk3.a("mccMnc");
    public static final vk3 m = vk3.a("applicationBuild");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        tk tkVar = (tk) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, tkVar.m());
        rb7Var.g(c, tkVar.j());
        rb7Var.g(d, tkVar.f());
        rb7Var.g(e, tkVar.d());
        rb7Var.g(f, tkVar.l());
        rb7Var.g(g, tkVar.k());
        rb7Var.g(f2827h, tkVar.h());
        rb7Var.g(f2828i, tkVar.e());
        rb7Var.g(j, tkVar.g());
        rb7Var.g(k, tkVar.c());
        rb7Var.g(l, tkVar.i());
        rb7Var.g(m, tkVar.b());
    }
}
