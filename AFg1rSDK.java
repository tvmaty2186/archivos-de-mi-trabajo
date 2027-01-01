package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1rSDK extends AFe1sSDK<Void> {

    @Nullable
    private final Throwable component1;

    @Nullable
    private final AFd1aSDK<String> component3;
    private final AFc1qSDK component4;

    public AFg1rSDK(AFf1uSDK aFf1uSDK, AFc1qSDK aFc1qSDK) {
        super(AFe1mSDK.GCDSDK, new AFe1mSDK[]{AFe1mSDK.RC_CDN}, "GCD-CHECK");
        this.component1 = aFf1uSDK.component1();
        this.component3 = ((AFe1dSDK) aFf1uSDK).component2;
        this.component4 = aFc1qSDK;
    }

    @Nullable
    private Map<String, Object> areAllFieldsValid() {
        String monetizationNetwork = this.component4.getMonetizationNetwork("attributionId", (String) null);
        if (monetizationNetwork == null) {
            return null;
        }
        try {
            new AFd1iSDK();
            return AFd1iSDK.getMediationNetwork(monetizationNetwork);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("[GCD] Failed to parse GCD response: ");
            sb.append(e.getMessage());
            AFLogger.afErrorLog(sb.toString(), e);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 1000L;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getRevenue() throws Exception {
        AFLogger.afDebugLog("[GCD-A01] Loading conversion data. Counter: ".concat(String.valueOf(this.component4.AFAdRevenueData("appsFlyerCount", 0))));
        long currencyIso4217Code = this.component4.getCurrencyIso4217Code("appsflyerConversionDataCacheExpiration", 0L);
        if (currencyIso4217Code != 0 && System.currentTimeMillis() - currencyIso4217Code > 5184000000L) {
            AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
            this.component4.AFAdRevenueData("sixtyDayConversionData", true);
            this.component4.getCurrencyIso4217Code("attributionId", (String) null);
            this.component4.getRevenue("appsflyerConversionDataCacheExpiration", 0L);
        }
        Map<String, Object> mapAreAllFieldsValid = areAllFieldsValid();
        if (mapAreAllFieldsValid != null) {
            try {
                if (!mapAreAllFieldsValid.containsKey("is_first_launch")) {
                    mapAreAllFieldsValid.put("is_first_launch", Boolean.FALSE);
                }
                AFg1nSDK.getMediationNetwork(mapAreAllFieldsValid);
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("[GCD] Error executing conversion data callback: ");
                sb.append(e.getLocalizedMessage());
                AFLogger.afErrorLog(sb.toString(), e);
            }
            return AFe1rSDK.SUCCESS;
        }
        try {
            if (this.component1 != null) {
                StringBuilder sb2 = new StringBuilder("Launch exception: ");
                sb2.append(this.component1.getMessage());
                AFg1nSDK.getMediationNetwork(sb2.toString());
                return AFe1rSDK.SUCCESS;
            }
            AFd1aSDK<String> aFd1aSDK = this.component3;
            if (aFd1aSDK != null && !aFd1aSDK.isSuccessful()) {
                StringBuilder sb3 = new StringBuilder("Launch status code: ");
                sb3.append(this.component3.getStatusCode());
                AFg1nSDK.getMediationNetwork(sb3.toString());
                return AFe1rSDK.SUCCESS;
            }
            return AFe1rSDK.FAILURE;
        } catch (Exception e2) {
            StringBuilder sb4 = new StringBuilder("[GCD] Error executing conversion data callback: ");
            sb4.append(e2.getLocalizedMessage());
            AFLogger.afErrorLog(sb4.toString(), e2);
        }
    }
}
