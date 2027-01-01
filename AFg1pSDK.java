package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1pSDK extends AFe1dSDK<Map<String, Object>> {
    private static final List<String> component4 = Arrays.asList("googleplay", "playstore", "googleplaystore");

    @Nullable
    private String AFInAppEventType;
    private final AFd1oSDK copy;

    @Nullable
    private Map<String, Object> copydefault;
    private final AFc1qSDK equals;
    private final AFh1vSDK hashCode;
    private final AFc1pSDK toString;

    public AFg1pSDK(@NonNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.GCDSDK, new AFe1mSDK[]{AFe1mSDK.RC_CDN}, aFc1dSDK, "GCD-FETCH");
        this.copy = aFc1dSDK.getMediationNetwork();
        this.equals = aFc1dSDK.component1();
        this.hashCode = aFc1dSDK.areAllFieldsValid();
        this.toString = aFc1dSDK.getMonetizationNetwork();
        this.AFAdRevenueData.add(AFe1mSDK.CONVERSION);
        this.AFAdRevenueData.add(AFe1mSDK.LAUNCH);
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<Map<String, Object>> getCurrencyIso4217Code(@NonNull String str) {
        String strConcat;
        String revenue = AFa1tSDK.getRevenue(this.equals, this.toString.component2());
        if (revenue == null || revenue.trim().isEmpty()) {
            strConcat = "";
        } else if (component4.contains(revenue.toLowerCase(Locale.getDefault()))) {
            AFLogger.afWarnLog("[GCD] AF detected using redundant Google-Play channel for attribution - " + revenue + ". Using without channel postfix.");
            strConcat = "";
        } else {
            strConcat = "-".concat(revenue);
        }
        AFd1nSDK<Map<String, Object>> currencyIso4217Code = this.copy.getCurrencyIso4217Code(strConcat, str);
        StringBuilder sb = new StringBuilder("[GCD-B01] URL: ");
        sb.append(currencyIso4217Code.getCurrencyIso4217Code.AFAdRevenueData);
        AFLogger.afInfoLog(sb.toString());
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        super.getMediationNetwork();
        Map<String, Object> map = this.copydefault;
        String str = this.AFInAppEventType;
        if (map != null) {
            AFg1nSDK.getMediationNetwork(map);
        } else if (str == null || str.isEmpty()) {
            AFg1nSDK.getMediationNetwork("Unknown error");
        } else {
            AFg1nSDK.getMediationNetwork(str);
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getRevenue() throws Exception {
        AFe1rSDK revenue;
        AFe1rSDK aFe1rSDK;
        if (((AFe1dSDK) this).component3.getRevenue()) {
            AFLogger.afDebugLog("[GCD-E03] 'isStopTracking' enabled");
            this.AFInAppEventType = "'isStopTracking' enabled";
            throw new AFe1oSDK();
        }
        AFe1rSDK aFe1rSDK2 = AFe1rSDK.FAILURE;
        int i2 = 0;
        while (i2 <= 2) {
            boolean z = true;
            boolean z2 = i2 >= 2;
            this.hashCode.copydefault = System.currentTimeMillis();
            try {
                try {
                    revenue = super.getRevenue();
                    ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
                    if (responseNetwork != null) {
                        int statusCode = responseNetwork.getStatusCode();
                        if (statusCode != 403 && statusCode < 500) {
                            z = false;
                        }
                        if (responseNetwork.isSuccessful() || statusCode == 404) {
                            Map<String, Object> map = (Map) responseNetwork.getBody();
                            int statusCode2 = responseNetwork.getStatusCode();
                            Boolean bool = (Boolean) map.get("iscache");
                            if (statusCode2 == 404) {
                                map.remove("error_reason");
                                map.remove("status_code");
                                map.put("af_status", "Organic");
                                map.put("af_message", "organic install");
                            }
                            if (bool != null && !bool.booleanValue()) {
                                this.equals.getRevenue("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                            }
                            if (map.containsKey("af_siteid")) {
                                if (map.containsKey(AFInAppEventParameterName.AF_CHANNEL)) {
                                    StringBuilder sb = new StringBuilder("[Invite] Detected App-Invite via channel: ");
                                    sb.append(map.get(AFInAppEventParameterName.AF_CHANNEL));
                                    AFLogger.afDebugLog(sb.toString());
                                } else {
                                    AFLogger.afDebugLog(String.format("[CrossPromotion] App was installed via %s's Cross Promotion", map.get("af_siteid")));
                                }
                            }
                            map.put("is_first_launch", Boolean.FALSE);
                            this.equals.getCurrencyIso4217Code("attributionId", new JSONObject(map).toString());
                            if (!this.equals.getMonetizationNetwork("sixtyDayConversionData", false)) {
                                map.put("is_first_launch", Boolean.TRUE);
                            }
                            this.copydefault = map;
                            aFe1rSDK = AFe1rSDK.SUCCESS;
                        } else {
                            if (!z2) {
                                if (!z) {
                                }
                            }
                            this.AFInAppEventType = "Error connection to server: ".concat(String.valueOf(statusCode));
                            aFe1rSDK = AFe1rSDK.FAILURE;
                        }
                        this.hashCode.AFAdRevenueData(i2);
                        AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
                        return aFe1rSDK;
                    }
                } catch (AFe1nSDK e) {
                    AFLogger.afDebugLog("[GCD-E05] AppsFlyer dev key is missing");
                    this.AFInAppEventType = "AppsFlyer dev key is missing";
                    throw e;
                } catch (Exception e2) {
                    StringBuilder sb2 = new StringBuilder("[GCD] Error: ");
                    sb2.append(e2.getMessage());
                    AFLogger.afErrorLog(sb2.toString(), e2, false, false);
                    revenue = AFe1rSDK.FAILURE;
                    if (z2) {
                        this.AFInAppEventType = e2.getMessage();
                        throw e2;
                    }
                }
                this.hashCode.AFAdRevenueData(i2);
                AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
                aFe1rSDK2 = revenue;
                i2++;
            } catch (Throwable th) {
                this.hashCode.AFAdRevenueData(i2);
                AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
                throw th;
            }
        }
        return aFe1rSDK2;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }
}
