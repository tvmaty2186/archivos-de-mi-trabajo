package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventParameters;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.dv9;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFa1ySDK implements Runnable {
    private final WeakReference<Context> AFAdRevenueData;
    private final Map<String, String> areAllFieldsValid;
    private final String component3;
    private final String component4;
    final String getCurrencyIso4217Code;
    final String getMediationNetwork;
    final String getMonetizationNetwork;
    private final String getRevenue;

    public AFa1ySDK(Context context, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        this.AFAdRevenueData = new WeakReference<>(context);
        this.getRevenue = str;
        this.component4 = str2;
        this.getMediationNetwork = str4;
        this.getMonetizationNetwork = str5;
        this.getCurrencyIso4217Code = str6;
        this.areAllFieldsValid = map;
        this.component3 = str3;
    }

    public static void AFAdRevenueData(boolean z, String str, String str2, String str3, String str4) {
        if (AFa1tSDK.getRevenue != null) {
            StringBuilder sbO = dv9.o("Validate callback parameters: ", str, " ", str2, " ");
            sbO.append(str3);
            AFLogger.afDebugLog(sbO.toString());
            if (z) {
                AFLogger.afDebugLog("Validate in app purchase success: ".concat(String.valueOf(str4)));
                AFa1tSDK.getRevenue.onValidateInApp();
                return;
            }
            AFLogger.afDebugLog("Validate in app purchase failed: ".concat(String.valueOf(str4)));
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFa1tSDK.getRevenue;
            if (str4 == null) {
                str4 = "Failed validating";
            }
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure(str4);
        }
    }

    private static AFf1rSDK getCurrencyIso4217Code(Context context, @NonNull AFh1hSDK aFh1hSDK) {
        AFa1tSDK revenue = AFa1tSDK.getRevenue();
        AFa1tSDK.getMediationNetwork(new Object[]{revenue, context}, 1660171219, -1660171210, System.identityHashCode(revenue));
        AFa1tSDK revenue2 = AFa1tSDK.getRevenue();
        AFc1dSDK aFc1dSDK = (AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue2}, 2094756742, -2094756729, System.identityHashCode(revenue2));
        aFh1hSDK.getCurrencyIso4217Code(aFc1dSDK.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0));
        AFf1rSDK aFf1rSDK = new AFf1rSDK(aFh1hSDK, aFc1dSDK);
        AFe1lSDK aFe1lSDKEquals = aFc1dSDK.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFf1rSDK));
        return aFf1rSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.getRevenue;
        if (str == null || str.length() == 0 || AppsFlyerLib.getInstance().isStopped()) {
            return;
        }
        try {
            Context context = this.AFAdRevenueData.get();
            if (context == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put("public-key", this.component4);
            map.put("sig-data", this.getMediationNetwork);
            map.put(InAppPurchaseMetaData.KEY_SIGNATURE, this.component3);
            Object map2 = new HashMap(map);
            Object obj = this.areAllFieldsValid;
            AFa1tSDK revenue = AFa1tSDK.getRevenue();
            String monetizationNetwork = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue}, 2094756742, -2094756729, System.identityHashCode(revenue))).component1().getMonetizationNetwork("referrer", "");
            AFi1zSDK aFi1zSDK = new AFi1zSDK();
            aFi1zSDK.component4 = monetizationNetwork;
            AFa1tSDK revenue2 = AFa1tSDK.getRevenue();
            Map<String, Object> monetizationNetwork2 = revenue2.getMonetizationNetwork(aFi1zSDK);
            monetizationNetwork2.put("price", this.getMonetizationNetwork);
            monetizationNetwork2.put("currency", this.getCurrencyIso4217Code);
            monetizationNetwork2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, map2);
            if (obj != null) {
                monetizationNetwork2.put("extra_prms", obj);
            }
            monetizationNetwork2.putAll(((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue2}, 2094756742, -2094756729, System.identityHashCode(revenue2))).AFInAppEventParameterName().getMonetizationNetwork());
            aFi1zSDK.getCurrencyIso4217Code((Map<String, ?>) monetizationNetwork2);
            getCurrencyIso4217Code(context, aFi1zSDK);
            map.put("dev_key", this.getRevenue);
            map.put(MBridgeConstans.APP_ID, context.getPackageName());
            map.put("uid", AppsFlyerLib.getInstance().getAppsFlyerUID(context));
            AFa1tSDK revenue3 = AFa1tSDK.getRevenue();
            AFh1oSDK aFh1oSDK = ((AFc1dSDK) AFa1tSDK.getMediationNetwork(new Object[]{revenue3}, 2094756742, -2094756729, System.identityHashCode(revenue3))).getMonetizationNetwork().getCurrencyIso4217Code.component3;
            AFb1mSDK aFb1mSDK = aFh1oSDK != null ? new AFb1mSDK(aFh1oSDK.getMediationNetwork, aFh1oSDK.component3) : null;
            String str2 = aFb1mSDK != null ? aFb1mSDK.getRevenue : null;
            if (str2 != null) {
                map.put("advertiserId", str2);
            }
            AFh1gSDK aFh1gSDK = (AFh1gSDK) new AFh1gSDK().getCurrencyIso4217Code(map);
            final AFf1rSDK currencyIso4217Code = getCurrencyIso4217Code(context, aFh1gSDK);
            aFh1gSDK.getMediationNetwork = new AppsFlyerRequestListener() { // from class: com.appsflyer.internal.AFa1ySDK.5
                @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                public final void onError(int i2, @NonNull String str3) {
                    ResponseNetwork responseNetwork;
                    if (i2 == 50 && (responseNetwork = ((AFe1dSDK) currencyIso4217Code).component2) != null) {
                        str3 = responseNetwork.toString();
                    }
                    AFa1ySDK aFa1ySDK = AFa1ySDK.this;
                    AFa1ySDK.AFAdRevenueData(false, aFa1ySDK.getMediationNetwork, aFa1ySDK.getMonetizationNetwork, aFa1ySDK.getCurrencyIso4217Code, str3);
                }

                @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                public final void onSuccess() {
                    try {
                        JSONObject jSONObject = new JSONObject((String) ((AFe1dSDK) currencyIso4217Code).component2.getBody());
                        AFLogger.afInfoLog("Validate response ok: ".concat(String.valueOf(jSONObject)));
                        boolean zOptBoolean = jSONObject.optBoolean("result");
                        AFa1ySDK aFa1ySDK = AFa1ySDK.this;
                        AFa1ySDK.AFAdRevenueData(zOptBoolean, aFa1ySDK.getMediationNetwork, aFa1ySDK.getMonetizationNetwork, aFa1ySDK.getCurrencyIso4217Code, jSONObject.toString());
                    } catch (Exception e) {
                        AFLogger.afErrorLog("Failed Validate request: ".concat(String.valueOf(e)), e);
                        AFa1ySDK aFa1ySDK2 = AFa1ySDK.this;
                        AFa1ySDK.AFAdRevenueData(false, aFa1ySDK2.getMediationNetwork, aFa1ySDK2.getMonetizationNetwork, aFa1ySDK2.getCurrencyIso4217Code, e.getMessage());
                    }
                }
            };
        } catch (Throwable th) {
            if (AFa1tSDK.getRevenue != null) {
                AFLogger.afErrorLog("Failed Validate request + ex", th);
                AFAdRevenueData(false, this.getMediationNetwork, this.getMonetizationNetwork, this.getCurrencyIso4217Code, th.getMessage());
            }
            AFLogger.afErrorLog(th.getMessage(), th);
        }
    }
}
