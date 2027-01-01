package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFf1xSDK extends AFe1dSDK<AFa1mSDK> {
    private int AFInAppEventParameterName;
    private int AFInAppEventType;
    private int AFKeystoreWrapper;

    @NotNull
    private final List<AFj1qSDK> AFLogger;

    @NotNull
    private final AFa1pSDK component4;

    @NotNull
    private final AFc1kSDK copy;

    @NotNull
    private final AFh1vSDK copydefault;

    @NotNull
    private final AFa1oSDK equals;

    @NotNull
    private final AFj1sSDK hashCode;

    @NotNull
    private final CountDownLatch registerClient;

    @NotNull
    private final AFc1pSDK toString;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] getMediationNetwork;
        public static final /* synthetic */ int[] getMonetizationNetwork;

        static {
            int[] iArr = new int[AFe1rSDK.values().length];
            try {
                iArr[AFe1rSDK.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1rSDK.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            getMediationNetwork = iArr;
            int[] iArr2 = new int[AFj1qSDK.AFa1ySDK.values().length];
            try {
                iArr2[AFj1qSDK.AFa1ySDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AFj1qSDK.AFa1ySDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            getMonetizationNetwork = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1xSDK(@NotNull AFa1pSDK aFa1pSDK, @NotNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.DLSDK, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, aFc1dSDK, "DdlSdk");
        aFa1pSDK.getClass();
        aFc1dSDK.getClass();
        this.component4 = aFa1pSDK;
        this.registerClient = new CountDownLatch(1);
        this.AFLogger = new ArrayList();
        AFc1pSDK monetizationNetwork = aFc1dSDK.getMonetizationNetwork();
        monetizationNetwork.getClass();
        this.toString = monetizationNetwork;
        AFc1kSDK aFc1kSDKAfErrorLog = aFc1dSDK.afErrorLog();
        aFc1kSDKAfErrorLog.getClass();
        this.copy = aFc1kSDKAfErrorLog;
        AFa1oSDK aFa1oSDKI = aFc1dSDK.i();
        aFa1oSDKI.getClass();
        this.equals = aFa1oSDKI;
        AFh1vSDK aFh1vSDKAreAllFieldsValid = aFc1dSDK.areAllFieldsValid();
        aFh1vSDKAreAllFieldsValid.getClass();
        this.copydefault = aFh1vSDKAreAllFieldsValid;
        AFj1sSDK aFj1sSDKRegisterClient = aFc1dSDK.registerClient();
        aFj1sSDKRegisterClient.getClass();
        this.hashCode = aFj1sSDKRegisterClient;
        AFj1qSDK[] currencyIso4217Code = aFj1sSDKRegisterClient.getCurrencyIso4217Code();
        currencyIso4217Code.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (AFj1qSDK aFj1qSDK : currencyIso4217Code) {
            if (aFj1qSDK != null && aFj1qSDK.component2 != AFj1qSDK.AFa1ySDK.NOT_STARTED) {
                arrayList.add(aFj1qSDK);
            }
        }
        this.AFInAppEventType = arrayList.size();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            final AFj1qSDK aFj1qSDK2 = (AFj1qSDK) obj;
            AFj1qSDK.AFa1ySDK aFa1ySDK = aFj1qSDK2.component2;
            int i3 = aFa1ySDK == null ? -1 : AFa1tSDK.getMonetizationNetwork[aFa1ySDK.ordinal()];
            if (i3 == 1) {
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1qSDK2.AFAdRevenueData.get("source") + " referrer collected earlier", false, 4, null);
                getMonetizationNetwork(aFj1qSDK2);
            } else if (i3 == 2) {
                aFj1qSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.j
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj2) {
                        AFf1xSDK.getMediationNetwork(aFj1qSDK2, this, observable, obj2);
                    }
                });
            }
        }
    }

    private static boolean AFAdRevenueData(AFj1qSDK aFj1qSDK) {
        Object obj = aFj1qSDK.AFAdRevenueData.get("click_ts");
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            if (System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l.longValue()) < 86400000) {
                return true;
            }
        }
        return false;
    }

    private final boolean equals() {
        Object obj = this.component4.getRevenue.get("referrers");
        List list = obj instanceof List ? (List) obj : null;
        return (list != null ? list.size() : 0) < this.AFInAppEventType && !this.component4.getRevenue.containsKey("referrers");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFj1qSDK aFj1qSDK, AFf1xSDK aFf1xSDK, Observable observable, Object obj) {
        aFf1xSDK.getClass();
        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1qSDK.AFAdRevenueData.get("source") + " referrer collected via observer", false, 4, null);
        observable.getClass();
        aFf1xSDK.getMonetizationNetwork((AFj1qSDK) observable);
    }

    private final void getMonetizationNetwork(AFj1qSDK aFj1qSDK) {
        if (AFAdRevenueData(aFj1qSDK)) {
            this.AFLogger.add(aFj1qSDK);
            this.registerClient.countDown();
            AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Added non-organic ".concat(aFj1qSDK.getClass().getSimpleName()), false, 4, null);
        } else {
            int i2 = this.AFKeystoreWrapper + 1;
            this.AFKeystoreWrapper = i2;
            if (i2 == this.AFInAppEventType) {
                this.registerClient.countDown();
            }
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final /* bridge */ /* synthetic */ AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0142  */
    @Override // com.appsflyer.internal.AFe1dSDK
    @NotNull
    public final AFd1nSDK<AFa1mSDK> getCurrencyIso4217Code(@NotNull String str) {
        Map mapH;
        String[] strArr;
        str.getClass();
        int i2 = this.AFInAppEventParameterName + 1;
        this.AFInAppEventParameterName = i2;
        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, dv9.h("Preparing request ", i2), false, 4, null);
        Map<String, Object> map = this.component4.getRevenue;
        if (this.AFInAppEventParameterName == 1) {
            map.put("is_first", Boolean.valueOf(this.toString.getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 0));
            map.put(Keys.WebAuth.QUERY_LANGUAGE, Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry());
            map.put("os", Build.VERSION.RELEASE);
            map.put("type", Build.MODEL);
            map.put("request_id", AFb1iSDK.getMediationNetwork(this.toString.getMediationNetwork));
            AFb1uSDK aFb1uSDK = this.copy.getMediationNetwork;
            if (aFb1uSDK != null && (strArr = aFb1uSDK.getMediationNetwork) != null) {
                map.put("sharing_filter", strArr);
            }
            AFh1oSDK aFh1oSDK = this.toString.getCurrencyIso4217Code.component3;
            Map<String, String> revenue = getRevenue(aFh1oSDK != null ? new AFb1mSDK(aFh1oSDK.getMediationNetwork, aFh1oSDK.component3) : null);
            if (revenue != null) {
                map.put("gaid", revenue);
            }
            Map<String, String> revenue2 = getRevenue(AFb1jSDK.getRevenue(this.toString.getRevenue.getRevenue));
            if (revenue2 != null) {
                map.put("oaid", revenue2);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        map.put("timestamp", simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        map.put("request_count", Integer.valueOf(this.AFInAppEventParameterName));
        List<AFj1qSDK> list = this.AFLogger;
        ArrayList arrayList = new ArrayList();
        for (AFj1qSDK aFj1qSDK : list) {
            if (aFj1qSDK.component2 == AFj1qSDK.AFa1ySDK.FINISHED) {
                Object obj = aFj1qSDK.AFAdRevenueData.get("referrer");
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 != null) {
                    Object obj2 = aFj1qSDK.AFAdRevenueData.get("source");
                    obj2.getClass();
                    mapH = kotlin.collections.b.h(new Pair("source", (String) obj2), new Pair("value", str2));
                } else {
                    mapH = null;
                }
            } else {
                mapH = null;
            }
            if (mapH != null) {
                arrayList.add(mapH);
            }
        }
        if (!arrayList.isEmpty()) {
            map.put("referrers", arrayList);
        }
        AFa1pSDK aFa1pSDK = this.component4;
        AFj1fSDK aFj1fSDK = new AFj1fSDK(this.toString, null, 2, null);
        String currencyIso4217Code = ((AFe1dSDK) this).component3.getCurrencyIso4217Code();
        Object obj3 = this.component4.getRevenue.get("timestamp");
        obj3.getClass();
        aFa1pSDK.component1 = aFj1fSDK.AFAdRevenueData(currencyIso4217Code, (String) obj3);
        AFh1vSDK aFh1vSDK = this.copydefault;
        int i3 = this.AFInAppEventParameterName;
        if (i3 <= 0 || i3 > 2) {
            AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i3))));
        } else {
            int i4 = i3 - 1;
            aFh1vSDK.component2[i4] = System.currentTimeMillis();
            if (i4 == 0) {
                long j = aFh1vSDK.areAllFieldsValid;
                if (j != 0) {
                    aFh1vSDK.AFAdRevenueData.put("from_fg", Long.valueOf(aFh1vSDK.component2[i4] - j));
                    aFh1vSDK.getCurrencyIso4217Code.getCurrencyIso4217Code("ddl", new JSONObject(aFh1vSDK.AFAdRevenueData).toString());
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
            }
        }
        AFd1nSDK<AFa1mSDK> mediationNetwork = ((AFe1dSDK) this).component1.getMediationNetwork(this.component4);
        mediationNetwork.getClass();
        return mediationNetwork;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    @NotNull
    public final AFe1rSDK getRevenue() {
        AFe1rSDK aFe1rSDK = AFe1rSDK.FAILURE;
        try {
            AFe1rSDK revenue = super.getRevenue();
            revenue.getClass();
            try {
                AFh1vSDK aFh1vSDK = this.copydefault;
                int i2 = this.AFInAppEventParameterName;
                if (i2 <= 0 || i2 > 2) {
                    AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i2))));
                } else {
                    int i3 = i2 - 1;
                    aFh1vSDK.component4[i3] = System.currentTimeMillis();
                    long j = aFh1vSDK.component2[i3];
                    if (j != 0) {
                        long[] jArr = aFh1vSDK.component1;
                        jArr[i3] = aFh1vSDK.component4[i3] - j;
                        aFh1vSDK.AFAdRevenueData.put("net", jArr);
                        aFh1vSDK.getCurrencyIso4217Code.getCurrencyIso4217Code("ddl", new JSONObject(aFh1vSDK.AFAdRevenueData).toString());
                    } else {
                        StringBuilder sb = new StringBuilder("Metrics: ddlStart[");
                        sb.append(i3);
                        sb.append("] ts is missing");
                        AFLogger.afInfoLog(sb.toString());
                    }
                }
                int i4 = AFa1tSDK.getMediationNetwork[revenue.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        return revenue;
                    }
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK = AFg1cSDK.DDL;
                    ResponseNetwork responseNetwork = ((AFe1dSDK) this).component2;
                    AFg1gSDK.d$default(aFLogger, aFg1cSDK, "Error occurred. Server response code = " + (responseNetwork != null ? Integer.valueOf(responseNetwork.getStatusCode()) : null), false, 4, null);
                    DeepLinkResult deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
                    this.copydefault.AFAdRevenueData(deepLinkResult, this.equals.component4);
                    this.equals.AFAdRevenueData(deepLinkResult);
                    return revenue;
                }
                ResponseNetwork responseNetwork2 = ((AFe1dSDK) this).component2;
                responseNetwork2.getClass();
                Object body = responseNetwork2.getBody();
                body.getClass();
                AFa1mSDK aFa1mSDK = (AFa1mSDK) body;
                DeepLink deepLink = aFa1mSDK.getCurrencyIso4217Code;
                if (deepLink != null) {
                    DeepLinkResult deepLinkResult2 = new DeepLinkResult(deepLink, null);
                    this.copydefault.AFAdRevenueData(deepLinkResult2, this.equals.component4);
                    this.equals.AFAdRevenueData(deepLinkResult2);
                    return revenue;
                }
                if (this.AFInAppEventParameterName > 1 || !aFa1mSDK.getGetMonetizationNetwork() || !equals()) {
                    DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, null);
                    this.copydefault.AFAdRevenueData(deepLinkResult3, this.equals.component4);
                    this.equals.AFAdRevenueData(deepLinkResult3);
                    return revenue;
                }
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Waiting for referrers...", false, 4, null);
                this.registerClient.await();
                AFh1vSDK aFh1vSDK2 = this.copydefault;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = aFh1vSDK2.component4[0];
                if (j2 != 0) {
                    aFh1vSDK2.AFAdRevenueData.put("rfr_wait", Long.valueOf(jCurrentTimeMillis - j2));
                    aFh1vSDK2.getCurrencyIso4217Code.getCurrencyIso4217Code("ddl", new JSONObject(aFh1vSDK2.AFAdRevenueData).toString());
                } else {
                    AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                }
                if (this.AFKeystoreWrapper != this.AFInAppEventType) {
                    return getRevenue();
                }
                DeepLinkResult deepLinkResult4 = new DeepLinkResult(null, null);
                this.copydefault.AFAdRevenueData(deepLinkResult4, this.equals.component4);
                this.equals.AFAdRevenueData(deepLinkResult4);
                return AFe1rSDK.SUCCESS;
            } catch (Exception e) {
                e = e;
                aFe1rSDK = revenue;
                Throwable cause = e.getCause();
                if (cause instanceof InterruptedException ? true : cause instanceof InterruptedIOException) {
                    AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", new TimeoutException());
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Timeout, didn't manage to find deferred deeplink after " + this.AFInAppEventParameterName + " attempt(s) within " + this.equals.component4 + " milliseconds", false, 4, null);
                    DeepLinkResult deepLinkResult5 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
                    this.copydefault.AFAdRevenueData(deepLinkResult5, this.equals.component4);
                    this.equals.AFAdRevenueData(deepLinkResult5);
                    return AFe1rSDK.TIMEOUT;
                }
                if (cause instanceof IOException) {
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Http Exception: the request was not sent to the server", false, 4, null);
                    DeepLinkResult deepLinkResult6 = new DeepLinkResult(null, DeepLinkResult.Error.NETWORK);
                    this.copydefault.AFAdRevenueData(deepLinkResult6, this.equals.component4);
                    this.equals.AFAdRevenueData(deepLinkResult6);
                    return aFe1rSDK;
                }
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Unexpected Exception: " + e, false, 4, null);
                DeepLinkResult deepLinkResult7 = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                this.copydefault.AFAdRevenueData(deepLinkResult7, this.equals.component4);
                this.equals.AFAdRevenueData(deepLinkResult7);
                return aFe1rSDK;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return this.equals.component4;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    private static Map<String, String> getRevenue(AFb1mSDK aFb1mSDK) {
        String str;
        if (aFb1mSDK == null || (str = aFb1mSDK.getRevenue) == null) {
            return null;
        }
        Boolean bool = aFb1mSDK.getCurrencyIso4217Code;
        if (bool == null || !bool.booleanValue()) {
            return kotlin.collections.b.h(new Pair("type", "unhashed"), new Pair("value", str));
        }
        return null;
    }
}
