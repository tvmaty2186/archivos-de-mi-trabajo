package com.appsflyer.internal;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1dSDK {
    public final int AFAdRevenueData;
    public final int getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final String getMonetizationNetwork;

    public AFh1dSDK(String str, int i2, int i3, long j) {
        this.getMonetizationNetwork = str;
        this.AFAdRevenueData = i2;
        this.getCurrencyIso4217Code = i3;
        this.getMediationNetwork = j;
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && AFh1dSDK.class == obj.getClass()) {
            AFh1dSDK aFh1dSDK = (AFh1dSDK) obj;
            if (this.AFAdRevenueData == aFh1dSDK.AFAdRevenueData && this.getCurrencyIso4217Code == aFh1dSDK.getCurrencyIso4217Code && this.getMediationNetwork == aFh1dSDK.getMediationNetwork && (str = this.getMonetizationNetwork) != null && str.equals(aFh1dSDK.getMonetizationNetwork)) {
                return true;
            }
        }
        return false;
    }

    public final String getMonetizationNetwork() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_ver", this.getMonetizationNetwork);
            jSONObject.put("min", this.AFAdRevenueData);
            jSONObject.put("expire", this.getCurrencyIso4217Code);
            jSONObject.put("ttl", this.getMediationNetwork);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final int hashCode() {
        String str = this.getMonetizationNetwork;
        return ((((((str != null ? str.hashCode() : 0) * 31) + this.AFAdRevenueData) * 31) + this.getCurrencyIso4217Code) * 31) + ((int) this.getMediationNetwork);
    }
}
