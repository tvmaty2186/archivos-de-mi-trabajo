package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import defpackage.id7;
import defpackage.jd7;
import defpackage.kx0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {
    public static final f a = new f();
    public static volatile jd7 b;

    public final synchronized jd7 a(PathProvider pathProvider) {
        jd7 jd7Var;
        try {
            pathProvider.getClass();
            jd7Var = b;
            if (jd7Var == null) {
                id7 id7Var = new id7();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                id7Var.d(60L, timeUnit);
                id7Var.a(60L, timeUnit);
                id7Var.k = null;
                id7Var.f3012h = true;
                id7Var.f3013i = true;
                ConfigManager.INSTANCE.getClass();
                long jG = ConfigManager.g();
                int iF = ConfigManager.f();
                String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
                absolutePath.getClass();
                long jMin = Math.min(jG, (PathProvider.a(absolutePath) * ((long) iF)) / 100);
                if (jMin > 0) {
                    id7Var.k = new kx0(pathProvider.getCleverCacheDir(), jMin);
                } else {
                    boolean z = u.a;
                    com.vungle.ads.internal.util.t.c("AssetDownloader", "cache disk capacity size <=0, no clever cache active.");
                }
                jd7 jd7Var2 = new jd7(id7Var);
                b = jd7Var2;
                jd7Var = jd7Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jd7Var;
    }
}
