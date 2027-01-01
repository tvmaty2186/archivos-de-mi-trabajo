package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFa1lSDK implements AFa1gSDK {

    @NotNull
    private final AFc1qSDK getMediationNetwork;

    public AFa1lSDK(@NotNull AFc1qSDK aFc1qSDK) {
        aFc1qSDK.getClass();
        this.getMediationNetwork = aFc1qSDK;
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    public final void getCurrencyIso4217Code() {
        this.getMediationNetwork.getMediationNetwork("deeplink_data");
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    @NotNull
    public final Map<String, Object> getMediationNetwork() {
        if (this.getMediationNetwork.AFAdRevenueData("deeplink_data")) {
            try {
                String monetizationNetwork = this.getMediationNetwork.getMonetizationNetwork("deeplink_data", (String) null);
                return monetizationNetwork == null ? kotlin.collections.b.d() : AFj1eSDK.getCurrencyIso4217Code(new JSONObject(monetizationNetwork));
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while parsing stored deeplink data", th, true, false);
            }
        }
        return kotlin.collections.b.d();
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    public final void getMediationNetwork(@NotNull Map<String, ? extends Object> map) {
        map.getClass();
        this.getMediationNetwork.getCurrencyIso4217Code("deeplink_data", new JSONObject(map).toString());
    }
}
