package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFb1qSDK {
    public final Map<String, Object> getRevenue = new HashMap();
    public Map<String, Object> getMediationNetwork = new HashMap();

    public final void getMonetizationNetwork(Map<String, Object> map) {
        if (!this.getRevenue.isEmpty()) {
            map.put("partner_data", this.getRevenue);
        }
        if (this.getMediationNetwork.isEmpty()) {
            return;
        }
        AFa1tSDK.getCurrencyIso4217Code(map).put("partner_data", this.getMediationNetwork);
        this.getMediationNetwork = new HashMap();
    }
}
