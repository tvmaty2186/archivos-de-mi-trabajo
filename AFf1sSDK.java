package com.appsflyer.internal;

import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.cd1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1sSDK extends AFf1rSDK {

    @NotNull
    private final AFh1lSDK hashCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1sSDK(@NotNull AFh1lSDK aFh1lSDK, @NotNull AFc1dSDK aFc1dSDK) {
        super(aFh1lSDK, aFc1dSDK);
        aFh1lSDK.getClass();
        aFc1dSDK.getClass();
        this.hashCode = aFh1lSDK;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        aFh1rSDK.getClass();
        super.getMonetizationNetwork(aFh1rSDK);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        AFAdRevenueData aFAdRevenueData = this.hashCode.copydefault;
        aFAdRevenueData.getClass();
        linkedHashMap.put("monetization_network", aFAdRevenueData.getMonetizationNetwork());
        linkedHashMap.put("event_revenue_currency", aFAdRevenueData.getCurrencyIso4217Code());
        linkedHashMap.put("mediation_network", aFAdRevenueData.getMediationNetwork().getValue());
        linkedHashMap.put("event_revenue", Double.valueOf(aFAdRevenueData.getRevenue()));
        Map<String, Object> map = this.hashCode.hashCode;
        if (map != null && !map.isEmpty()) {
            List listI = cd1.i("ad_type", "ad_unit", AdRevenueScheme.COUNTRY, AdRevenueScheme.PLACEMENT);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (listI.contains(key)) {
                    linkedHashMap.put(key, value);
                } else {
                    linkedHashMap2.put(key, value);
                }
            }
            linkedHashMap.put("custom_parameters", linkedHashMap2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("name", "adrevenue_sdk");
        linkedHashMap3.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, linkedHashMap);
        Map<String, Object> map2 = aFh1rSDK.getRevenue;
        map2.getClass();
        map2.put("ad_network", linkedHashMap3);
    }
}
