package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1uSDK extends AFf1rSDK {

    @Nullable
    private final AFh1uSDK AFInAppEventParameterName;

    @NonNull
    private final AppsFlyerProperties AFInAppEventType;

    @NonNull
    private final AFa1gSDK AFKeystoreWrapper;

    @NonNull
    private final AFf1oSDK AFLogger;
    public Map<String, Object> copy;

    @NonNull
    private final AFc1qSDK copydefault;

    @NonNull
    private final AFj1sSDK hashCode;

    @NonNull
    private final AFh1vSDK registerClient;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1uSDK$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] AFAdRevenueData;

        static {
            int[] iArr = new int[AFj1qSDK.AFa1ySDK.values().length];
            AFAdRevenueData = iArr;
            try {
                iArr[AFj1qSDK.AFa1ySDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFAdRevenueData[AFj1qSDK.AFa1ySDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AFf1uSDK(@NonNull AFh1rSDK aFh1rSDK, @NonNull AFc1dSDK aFc1dSDK) {
        super(aFh1rSDK, aFc1dSDK);
        this.hashCode = aFc1dSDK.registerClient();
        this.copydefault = aFc1dSDK.component1();
        this.registerClient = aFc1dSDK.areAllFieldsValid();
        this.AFLogger = aFc1dSDK.component3();
        this.AFInAppEventType = AppsFlyerProperties.getInstance();
        this.AFKeystoreWrapper = aFc1dSDK.afErrorLogForExcManagerOnly();
        this.AFInAppEventParameterName = aFc1dSDK.afVerboseLog();
        this.AFAdRevenueData.add(AFe1mSDK.RESOLVE_ESP);
        this.AFAdRevenueData.add(AFe1mSDK.DLSDK);
    }

    private boolean equals() {
        ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
        boolean z = this.getMediationNetwork == AFe1rSDK.FAILURE && responseNetwork != null && responseNetwork.getStatusCode() / 500 == 1;
        AFe1mSDK aFe1mSDK = this.getCurrencyIso4217Code;
        return z && (aFe1mSDK == AFe1mSDK.CONVERSION || aFe1mSDK == AFe1mSDK.ATTR);
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return super.getCurrencyIso4217Code() || equals();
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        super.getMediationNetwork();
        AFh1vSDK aFh1vSDK = this.registerClient;
        int i2 = ((AFf1rSDK) this).component4.component2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i2 == 1) {
            long j = aFh1vSDK.component3;
            if (j == 0) {
                AFLogger.afInfoLog("Metrics: launch start ts is missing");
                return;
            }
            aFh1vSDK.getMonetizationNetwork.put("net", Long.valueOf(jCurrentTimeMillis - j));
            aFh1vSDK.getCurrencyIso4217Code.getCurrencyIso4217Code("first_launch", new JSONObject(aFh1vSDK.getMonetizationNetwork).toString());
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        AFh1uSDK aFh1uSDK;
        AFh1uSDK aFh1uSDK2;
        super.getMonetizationNetwork(aFh1rSDK);
        int i2 = aFh1rSDK.component2;
        this.registerClient.getCurrencyIso4217Code(i2);
        Map map = (Map) aFh1rSDK.getRevenue.get("meta");
        if (map == null) {
            map = new HashMap();
            aFh1rSDK.getRevenue.put("meta", map);
        }
        if (!aFh1rSDK.getRevenue.containsKey("af_deeplink")) {
            aFh1rSDK.getCurrencyIso4217Code(this.AFKeystoreWrapper.getMediationNetwork());
        }
        AFi1vSDK aFi1vSDKAFAdRevenueData = this.AFLogger.AFAdRevenueData();
        if (aFi1vSDKAFAdRevenueData != null) {
            HashMap map2 = new HashMap();
            map2.put("cdn_token", aFi1vSDKAFAdRevenueData.getMediationNetwork);
            String str = aFi1vSDKAFAdRevenueData.getCurrencyIso4217Code;
            if (str != null) {
                map2.put("c_ver", str);
            }
            long j = aFi1vSDKAFAdRevenueData.AFAdRevenueData;
            if (j > 0) {
                map2.put("latency", Long.valueOf(j));
            }
            long j2 = aFi1vSDKAFAdRevenueData.getMonetizationNetwork;
            if (j2 > 0) {
                map2.put("delay", Long.valueOf(j2));
            }
            int i3 = aFi1vSDKAFAdRevenueData.getRevenue;
            if (i3 > 0) {
                map2.put("res_code", Integer.valueOf(i3));
            }
            if (aFi1vSDKAFAdRevenueData.component3 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(aFi1vSDKAFAdRevenueData.component3.getClass().getSimpleName());
                sb.append(": ");
                sb.append(aFi1vSDKAFAdRevenueData.component3.getMessage());
                map2.put("error", sb.toString());
            }
            AFi1ySDK aFi1ySDK = aFi1vSDKAFAdRevenueData.component2;
            if (aFi1ySDK != null) {
                map2.put("sig", aFi1ySDK.toString());
            }
            String str2 = aFi1vSDKAFAdRevenueData.component4;
            if (str2 != null) {
                map2.put("cdn_cache_status", str2);
            }
            map.put(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, map2);
        }
        this.equals.getMonetizationNetwork(aFh1rSDK.getRevenue);
        if (i2 == 1) {
            if (this.AFInAppEventType.getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
                aFh1rSDK.getRevenue.put("wait_cid", Boolean.toString(true));
            }
            HashMap map3 = new HashMap(this.registerClient.AFAdRevenueData);
            this.registerClient.getCurrencyIso4217Code.getMediationNetwork("ddl");
            if (!map3.isEmpty()) {
                map.put("ddl", map3);
            }
            HashMap map4 = new HashMap(this.registerClient.getMonetizationNetwork);
            if (!map4.isEmpty()) {
                map.put("first_launch", map4);
            }
            AFh1uSDK aFh1uSDK3 = this.AFInAppEventParameterName;
            if (aFh1uSDK3 != null) {
                aFh1uSDK3.getCurrencyIso4217Code(aFh1rSDK);
            }
        } else if (i2 == 2) {
            HashMap map5 = new HashMap(this.registerClient.getMonetizationNetwork);
            if (!map5.isEmpty()) {
                map.put("first_launch", map5);
            }
            this.registerClient.getCurrencyIso4217Code.getMediationNetwork("first_launch");
            if ((aFh1rSDK instanceof AFh1kSDK) && (aFh1uSDK2 = this.AFInAppEventParameterName) != null && !aFh1uSDK2.getMonetizationNetwork()) {
                this.AFInAppEventParameterName.getMediationNetwork(aFh1rSDK);
            }
        }
        if (map.isEmpty()) {
            aFh1rSDK.getRevenue.remove("meta");
        }
        if (i2 <= 2) {
            ArrayList arrayList = new ArrayList();
            for (AFj1qSDK aFj1qSDK : this.hashCode.getCurrencyIso4217Code()) {
                boolean z = aFj1qSDK instanceof AFi1aSDK;
                int i4 = AnonymousClass1.AFAdRevenueData[aFj1qSDK.component2.ordinal()];
                if (i4 == 1) {
                    if (z) {
                        aFh1rSDK.getMonetizationNetwork("rfr", ((AFi1aSDK) aFj1qSDK).getMediationNetwork);
                        this.copydefault.AFAdRevenueData(AppsFlyerProperties.NEW_REFERRER_SENT, true);
                    }
                    arrayList.add(aFj1qSDK.AFAdRevenueData);
                } else if (i4 == 2 && i2 == 2 && !z) {
                    HashMap map6 = new HashMap();
                    map6.put("source", aFj1qSDK.areAllFieldsValid);
                    map6.put("response", "TIMEOUT");
                    map6.put("type", aFj1qSDK.component1);
                    arrayList.add(map6);
                }
            }
            if (!arrayList.isEmpty()) {
                aFh1rSDK.getMonetizationNetwork("referrers", arrayList);
            }
            Object obj = this.copy;
            if (obj != null) {
                aFh1rSDK.getMonetizationNetwork("fb_ddl", obj);
            }
        }
        if (aFh1rSDK.getMonetizationNetwork() == AFe1mSDK.LAUNCH && (aFh1uSDK = this.AFInAppEventParameterName) != null && aFh1uSDK.getRevenue()) {
            this.AFInAppEventParameterName.AFAdRevenueData(aFh1rSDK);
        }
        this.equals.getMediationNetwork(aFh1rSDK);
    }
}
