package com.newleaf.app.android.victor.ad.cmsAd;

import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.core.LoadInfoCallback;
import com.cms.ad.sdk.core.LoadSuccessInfo;
import defpackage.rv;
import defpackage.s2b;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements LoadInfoCallback {
    @Override // com.cms.ad.sdk.core.LoadInfoCallback
    public final void loadSuccess(LoadSuccessInfo loadSuccessInfo) {
        loadSuccessInfo.getClass();
        rv.S("RsAdManager", "loadSuccess loadSuccessInfo=" + loadSuccessInfo);
        if (loadSuccessInfo.getAdType() == Const.AdType.REWARD) {
            Lazy lazy = s2b.a;
            if (s2b.p(3) || !c.f.compareAndSet(false, true)) {
                return;
            }
            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RsAdManager$initProLoadEcpmReport$1$loadSuccess$2(loadSuccessInfo, null));
        }
    }
}
