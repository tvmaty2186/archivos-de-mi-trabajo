package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.mbridge.msdk.MBridgeConstans;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AFe1gSDK extends AFe1dSDK<String> {

    @NotNull
    private final AFe1mSDK component4;

    @NotNull
    private final Map<String, Object> copy;

    @NotNull
    private final AFc1qSDK copydefault;

    @NotNull
    private final AFf1dSDK equals;

    @NotNull
    private final AFg1qSDK hashCode;

    @NotNull
    private final AFc1pSDK toString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFe1gSDK(@NotNull AFe1mSDK aFe1mSDK, @NotNull AFe1mSDK[] aFe1mSDKArr, @NotNull AFc1dSDK aFc1dSDK, @Nullable String str, @NotNull Map<String, ? extends Object> map) {
        super(aFe1mSDK, aFe1mSDKArr, aFc1dSDK, null);
        aFe1mSDK.getClass();
        aFe1mSDKArr.getClass();
        aFc1dSDK.getClass();
        map.getClass();
        this.component4 = aFe1mSDK;
        this.copy = map;
        AFc1pSDK monetizationNetwork = aFc1dSDK.getMonetizationNetwork();
        monetizationNetwork.getClass();
        this.toString = monetizationNetwork;
        AFc1qSDK aFc1qSDKComponent1 = aFc1dSDK.component1();
        aFc1qSDKComponent1.getClass();
        this.copydefault = aFc1qSDKComponent1;
        AFg1qSDK aFg1qSDKComponent2 = aFc1dSDK.component2();
        aFg1qSDKComponent2.getClass();
        this.hashCode = aFg1qSDKComponent2;
        AFf1dSDK aFf1dSDKForce = aFc1dSDK.force();
        aFf1dSDKForce.getClass();
        this.equals = aFf1dSDKForce;
    }

    public boolean areAllFieldsValid() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return true;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    @Nullable
    public final AFd1nSDK<String> getCurrencyIso4217Code(@NotNull String str) {
        AFd1cSDK aFd1cSDK;
        str.getClass();
        Map<String, Object> mapR = kotlin.collections.b.r(this.copy);
        String mediationNetwork = getMediationNetwork(mapR);
        String monetizationNetwork = getMonetizationNetwork(mapR);
        Map<String, Object> linkedHashMap = new LinkedHashMap<>(mapR);
        getCurrencyIso4217Code(linkedHashMap, mediationNetwork);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String strComponent3 = this.toString.component3();
        if (strComponent3 != null && !StringsKt.V(strComponent3)) {
            linkedHashMap2.put("advertising_id", strComponent3);
        }
        AFb1mSDK revenue = AFb1jSDK.getRevenue(this.toString.getRevenue.getRevenue);
        String str2 = null;
        String str3 = revenue != null ? revenue.getRevenue : null;
        if (str3 != null && !StringsKt.V(str3)) {
            linkedHashMap2.put("oaid", str3);
        }
        AFb1mSDK aFb1mSDKL_ = AFb1jSDK.l_(this.toString.getRevenue.getRevenue.getContentResolver());
        String str4 = aFb1mSDKL_ != null ? aFb1mSDKL_.getRevenue : null;
        if (str4 != null && !StringsKt.V(str4)) {
            linkedHashMap2.put("amazon_aid", str4);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            linkedHashMap.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        } else {
            String currencyIso4217Code = ((AFe1dSDK) this).component3.getCurrencyIso4217Code(this.copydefault);
            if (currencyIso4217Code != null && !StringsKt.V(currencyIso4217Code)) {
                linkedHashMap2.put("imei", currencyIso4217Code);
            }
        }
        String mediationNetwork2 = AFb1iSDK.getMediationNetwork(this.toString.getMediationNetwork);
        if (mediationNetwork2 == null) {
            mediationNetwork2 = "";
        }
        linkedHashMap2.put("appsflyer_id", mediationNetwork2);
        linkedHashMap2.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap2.put("sdk_version", "6.17.1");
        if (monetizationNetwork != null && !StringsKt.V(monetizationNetwork)) {
            linkedHashMap2.put("sdk_connector_version", monetizationNetwork);
        }
        this.hashCode.getMediationNetwork(linkedHashMap2, this.component4);
        linkedHashMap.put("device_data", linkedHashMap2);
        this.equals.getMonetizationNetwork(linkedHashMap, this.component4);
        AFd1nSDK<String> monetizationNetwork2 = getMonetizationNetwork(linkedHashMap, str, mediationNetwork);
        if (monetizationNetwork2 != null && (aFd1cSDK = monetizationNetwork2.getCurrencyIso4217Code) != null) {
            str2 = aFd1cSDK.AFAdRevenueData;
        }
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            AFh1ySDK.getRevenue(toString() + ": preparing data: ", jSONObject);
            AFd1pSDK aFd1pSDK = this.areAllFieldsValid;
            String string = jSONObject.toString();
            string.getClass();
            aFd1pSDK.getCurrencyIso4217Code(str2, string);
        }
        return monetizationNetwork2;
    }

    @Nullable
    public String getMediationNetwork(@NotNull Map<String, Object> map) {
        map.getClass();
        return null;
    }

    @Nullable
    public abstract AFd1nSDK<String> getMonetizationNetwork(@NotNull Map<String, Object> map, @NotNull String str, @Nullable String str2);

    @Nullable
    public String getMonetizationNetwork(@NotNull Map<String, Object> map) {
        map.getClass();
        return null;
    }

    public void getCurrencyIso4217Code(@NotNull Map<String, Object> map, @Nullable String str) {
        map.getClass();
        map.put(MBridgeConstans.APP_ID, this.toString.getRevenue.getRevenue.getPackageName());
        String revenue = AFc1pSDK.getRevenue();
        if (revenue != null) {
            map.put("cuid", revenue);
        }
        map.put("app_version_name", this.toString.n_().versionName);
        if (areAllFieldsValid()) {
            map.put("event_timestamp", Long.valueOf(this.hashCode.getRevenue()));
        }
        if (str != null) {
            map.put("billing_lib_version", str);
        }
    }
}
