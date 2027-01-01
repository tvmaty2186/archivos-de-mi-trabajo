package com.appsflyer.internal;

import androidx.core.app.NotificationCompat;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFh1vSDK {
    public final Map<String, Object> AFAdRevenueData;
    public long areAllFieldsValid;
    public final long[] component1;
    public final long[] component2;
    public long component3;
    public final long[] component4;
    public long copy;
    public long copydefault;
    public final AFc1qSDK getCurrencyIso4217Code;
    public final Map<String, Object> getMediationNetwork;
    public final Map<String, Object> getMonetizationNetwork;
    public long getRevenue;

    public AFh1vSDK(AFc1qSDK aFc1qSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.getMonetizationNetwork = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.AFAdRevenueData = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.getMediationNetwork = concurrentHashMap3;
        this.getRevenue = 0L;
        this.areAllFieldsValid = 0L;
        this.component2 = new long[2];
        this.component4 = new long[2];
        this.component1 = new long[2];
        this.component3 = 0L;
        this.copydefault = 0L;
        this.getCurrencyIso4217Code = aFc1qSDK;
        concurrentHashMap.putAll(getRevenue("first_launch"));
        concurrentHashMap2.putAll(getRevenue("ddl"));
        concurrentHashMap3.putAll(getRevenue("gcd"));
        this.copy = aFc1qSDK.getCurrencyIso4217Code("prev_session_dur", 0L);
    }

    private Map<String, Object> getRevenue(String str) {
        Map<String, Object> map = Collections.EMPTY_MAP;
        String monetizationNetwork = this.getCurrencyIso4217Code.getMonetizationNetwork(str, (String) null);
        if (monetizationNetwork != null) {
            try {
                return AFg1lSDK.getMediationNetwork(new JSONObject(monetizationNetwork));
            } catch (Exception e) {
                AFLogger.afErrorLog("Error while parsing cached json data", e, true);
            }
        }
        return map;
    }

    public final void AFAdRevenueData(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.copydefault;
        if (j != 0) {
            this.getMediationNetwork.put("net", Long.valueOf(jCurrentTimeMillis - j));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.getMediationNetwork.put("retries", Integer.valueOf(i2));
        this.getCurrencyIso4217Code.getCurrencyIso4217Code("gcd", new JSONObject(this.getMediationNetwork).toString());
    }

    public final void getCurrencyIso4217Code() {
        this.areAllFieldsValid = System.currentTimeMillis();
        if (getMediationNetwork()) {
            long j = this.getRevenue;
            if (j == 0) {
                AFLogger.afInfoLog("Metrics: init ts is missing");
                return;
            }
            this.getMonetizationNetwork.put("init_to_fg", Long.valueOf(this.areAllFieldsValid - j));
            this.getCurrencyIso4217Code.getCurrencyIso4217Code("first_launch", new JSONObject(this.getMonetizationNetwork).toString());
        }
    }

    public final boolean getMediationNetwork() {
        return this.getCurrencyIso4217Code.AFAdRevenueData("appsFlyerCount", 0) == 0;
    }

    public final void getMonetizationNetwork(AFh1tSDK aFh1tSDK) {
        if (getMediationNetwork()) {
            this.getMonetizationNetwork.put("start_with", aFh1tSDK.toString());
            this.getCurrencyIso4217Code.getCurrencyIso4217Code("first_launch", new JSONObject(this.getMonetizationNetwork).toString());
        }
    }

    public final void getCurrencyIso4217Code(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.component3 = jCurrentTimeMillis;
        if (i2 == 1) {
            long j = this.areAllFieldsValid;
            if (j != 0) {
                this.getMonetizationNetwork.put("from_fg", Long.valueOf(jCurrentTimeMillis - j));
                this.getCurrencyIso4217Code.getCurrencyIso4217Code("first_launch", new JSONObject(this.getMonetizationNetwork).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: fg ts is missing");
        }
    }

    public final void AFAdRevenueData(DeepLinkResult deepLinkResult, long j) {
        this.AFAdRevenueData.put(NotificationCompat.CATEGORY_STATUS, deepLinkResult.getStatus().toString());
        this.AFAdRevenueData.put("timeout_value", Long.valueOf(j));
        this.getCurrencyIso4217Code.getCurrencyIso4217Code("ddl", new JSONObject(this.AFAdRevenueData).toString());
    }
}
