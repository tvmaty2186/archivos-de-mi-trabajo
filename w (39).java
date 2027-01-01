package com.vungle.ads.internal.network;

import com.vungle.ads.UserAgentError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.l2;
import defpackage.ap1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w implements ap1 {
    public final /* synthetic */ VungleApiClient a;
    public final /* synthetic */ l2 b;

    public w(VungleApiClient vungleApiClient, l2 l2Var) {
        this.a = vungleApiClient;
        this.b = l2Var;
    }

    @Override // defpackage.ap1
    public final void accept(Object obj) throws Throwable {
        String str;
        String property = (String) obj;
        if ((property == null || property.length() == 0) && ((str = this.a.f2529i) == null || str.length() == 0)) {
            ((com.vungle.ads.internal.platform.c) this.a.b).getClass();
            property = System.getProperty("http.agent");
        }
        if (property == null || property.length() == 0) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleApiClient", "All UA sources failed, logging USER_AGENT_ERROR");
            new UserAgentError().logErrorNoReturnValue$vungle_ads_release();
        } else {
            this.b.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, this.b, (com.vungle.ads.internal.util.s) null, 6);
            this.a.f2529i = property;
        }
    }
}
