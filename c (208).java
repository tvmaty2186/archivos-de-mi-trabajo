package com.newleaf.app.android.victor.deeplink;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c {
    public final /* synthetic */ d a;

    public /* synthetic */ c(d dVar) {
        this.a = dVar;
    }

    public final void a(String str) {
        String strValueOf = String.valueOf(str != null ? str.toString() : null);
        d dVar = this.a;
        d.d(dVar, "gp_end", strValueOf, null, 4);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "google CampaignTask", new GoogleDeepLinkHandler$getGoogleUacInfo$task$1$2(dVar, null), new GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3(str, dVar, null));
    }
}
