package com.appsflyer.internal;

import com.appsflyer.AppsFlyerConsent;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1kSDK {

    @Nullable
    public String AFAdRevenueData;

    @Nullable
    public AppsFlyerConsent areAllFieldsValid;

    @Nullable
    public AFd1hSDK component1;
    public boolean component2;

    @Nullable
    public AFh1oSDK component3;
    public boolean component4;

    @Nullable
    public AFb1gSDK copy;

    @Nullable
    public String getCurrencyIso4217Code;

    @Nullable
    public AFb1uSDK getMediationNetwork;

    @Nullable
    public AFb1qSDK getMonetizationNetwork;

    @Nullable
    public String getRevenue;

    public final boolean AFAdRevenueData() {
        return this.component2;
    }

    public final synchronized void getCurrencyIso4217Code(@Nullable AFd1hSDK aFd1hSDK) {
        this.component1 = aFd1hSDK;
    }

    public final boolean getMediationNetwork() {
        return this.component4;
    }
}
