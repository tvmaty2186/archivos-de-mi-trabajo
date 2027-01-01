package com.vungle.ads.internal.load;

import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a2c;
import defpackage.shb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements com.vungle.ads.internal.network.a {
    public final /* synthetic */ l a;
    public final /* synthetic */ j3 b;

    public k(l lVar, j3 j3Var) {
        this.a = lVar;
        this.b = j3Var;
    }

    public static final void a(l lVar, j3 j3Var, com.vungle.ads.internal.network.o oVar) {
        lVar.getClass();
        j3Var.getClass();
        if (lVar.h().b(j3Var.b()) > 0) {
            lVar.a(new AdRetryError().setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
            return;
        }
        if (oVar != null && !oVar.c()) {
            lVar.a(new APIFailedStatusCodeError(lVar.l() + " API: " + oVar.b()).setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
            return;
        }
        i0 i0Var = oVar != null ? (i0) oVar.a() : null;
        if ((i0Var != null ? i0Var.c() : null) != null) {
            lVar.a(i0Var, new k2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
            return;
        }
        lVar.a(new AdResponseEmptyError(lVar.l() + " ad response is empty").setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(com.vungle.ads.internal.network.o oVar) {
        l lVar = this.a;
        ((com.vungle.ads.internal.executor.d) lVar.c).b.execute(new shb(lVar, 23, this.b, oVar));
    }

    @Override // com.vungle.ads.internal.network.a
    public final void a(Throwable th) {
        l lVar = this.a;
        ((com.vungle.ads.internal.executor.d) lVar.c).b.execute(new a2c(29, lVar, th));
    }

    public static final void a(l lVar, Throwable th) {
        lVar.getClass();
        lVar.a(l.a(lVar, th).setLogEntry$vungle_ads_release(lVar.e()).logError$vungle_ads_release());
    }
}
