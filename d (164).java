package com.newleaf.app.android.victor.deeplink;

import android.app.Application;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import defpackage.kw3;
import defpackage.lz0;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final b a;
    public AppLinkDetail b;

    public d(b bVar) {
        bVar.getClass();
        this.a = bVar;
    }

    public static /* synthetic */ void d(d dVar, String str, String str2, Integer num, int i2) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            num = -1;
        }
        dVar.c(num, str, str2);
    }

    public final void a() {
        d(this, "invoke", null, null, 6);
        Application application = AppConfig.INSTANCE.getApplication();
        c cVar = new c(this);
        kw3 kw3Var = new kw3(this, 3);
        lz0 lz0Var = new lz0();
        lz0Var.a = 3000;
        lz0Var.b = 10;
        lz0Var.c = "yTGkY5JkerFPLsPV7m3ZbQ";
        lz0Var.d = "5B7F395C6EA52C755DEF13C8470B0F93";
        lz0Var.e = application;
        lz0Var.g = cVar;
        lz0Var.f3608h = kw3Var;
        lz0Var.execute(new Void[0]);
    }

    public final void b() {
        d(this, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, null, 6);
    }

    public final void c(Integer num, String str, String str2) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new GoogleDeepLinkHandler$googleUacLinkReport$1(str, this, str2, num, null));
    }
}
