package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFa1qSDK {
    @Nullable
    public static JSONObject getRevenue(String str) {
        JSONObject jSONObjectAFAdRevenueData = AFg1lSDK.AFAdRevenueData(str);
        if (jSONObjectAFAdRevenueData != null) {
            try {
                if (jSONObjectAFAdRevenueData.has("ol_id")) {
                    String strOptString = jSONObjectAFAdRevenueData.optString("ol_scheme", null);
                    String strOptString2 = jSONObjectAFAdRevenueData.optString("ol_domain", null);
                    String strOptString3 = jSONObjectAFAdRevenueData.optString("ol_ver", null);
                    if (strOptString != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_SCHEME, strOptString);
                    }
                    if (strOptString2 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_DOMAIN, strOptString2);
                    }
                    if (strOptString3 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_VERSION, strOptString3);
                        return jSONObjectAFAdRevenueData;
                    }
                }
            } catch (Throwable th) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
                StringBuilder sb = new StringBuilder("Error in handleResponse: ");
                sb.append(th.getMessage());
                aFLogger.e(aFg1cSDK, sb.toString(), th, false, false, true);
                AFa1tSDK revenue = AFa1tSDK.getRevenue();
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue}, 2094756742, -2094756729, System.identityHashCode(revenue))).copydefault().getMonetizationNetwork();
                AFa1tSDK revenue2 = AFa1tSDK.getRevenue();
                ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue2}, 2094756742, -2094756729, System.identityHashCode(revenue2))).copydefault().getRevenue();
            }
        }
        return jSONObjectAFAdRevenueData;
    }
}
