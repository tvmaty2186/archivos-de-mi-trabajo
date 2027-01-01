package defpackage;

import android.os.Build;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h60 implements qb7 {
    public static final h60 a = new h60();
    public static final vk3 b = vk3.a(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    public static final vk3 c = vk3.a("versionName");
    public static final vk3 d = vk3.a("appBuildVersion");
    public static final vk3 e = vk3.a("deviceManufacturer");
    public static final vk3 f = vk3.a("currentProcessDetails");
    public static final vk3 g = vk3.a("appProcessDetails");

    @Override // defpackage.s83
    public final void a(Object obj, Object obj2) {
        kk kkVar = (kk) obj;
        rb7 rb7Var = (rb7) obj2;
        rb7Var.g(b, kkVar.a);
        rb7Var.g(c, kkVar.b);
        rb7Var.g(d, kkVar.c);
        rb7Var.g(e, Build.MANUFACTURER);
        rb7Var.g(f, kkVar.d);
        rb7Var.g(g, kkVar.e);
    }
}
