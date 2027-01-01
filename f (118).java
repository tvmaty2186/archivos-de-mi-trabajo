package com.newleaf.app.android.victor.deeplink;

import com.android.installreferrer.api.InstallReferrerClient;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final b a;
    public InstallReferrerClient b;
    public AppLinkDetail c;
    public long d;

    public f(b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.d = System.currentTimeMillis();
    }

    public static void a(f fVar, String str, String str2, long j, Integer num, int i2) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            j = -1;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            num = -1;
        }
        fVar.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new GoogleInstallRefferrerHandler$googleRefferrerLinkReport$1(str, fVar, str3, j2, num, null));
    }

    public final void b() {
        a(this, "invoke", null, 0L, null, 14);
        this.d = System.currentTimeMillis();
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(AppConfig.INSTANCE.getApplication()).build();
        installReferrerClientBuild.getClass();
        this.b = installReferrerClientBuild;
        installReferrerClientBuild.startConnection(new e(this));
    }
}
