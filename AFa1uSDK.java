package com.appsflyer.internal;

import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFa1uSDK implements Runnable {

    @Nullable
    private final Map<String, Object> AFAdRevenueData;

    @NotNull
    private final AFh1rSDK getMediationNetwork;

    @NotNull
    private final AFc1dSDK getMonetizationNetwork;

    public AFa1uSDK(@NotNull AFc1dSDK aFc1dSDK, @NotNull AFh1rSDK aFh1rSDK, @Nullable Map<String, ? extends Object> map) {
        aFc1dSDK.getClass();
        aFh1rSDK.getClass();
        this.getMonetizationNetwork = aFc1dSDK;
        this.getMediationNetwork = aFh1rSDK;
        this.AFAdRevenueData = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFe1sSDK aFf1sSDK;
        if (this.getMediationNetwork.getMediationNetwork()) {
            AFf1uSDK aFf1uSDK = new AFf1uSDK(this.getMediationNetwork, this.getMonetizationNetwork);
            aFf1uSDK.copy = this.AFAdRevenueData;
            aFf1sSDK = aFf1uSDK;
        } else {
            aFf1sSDK = this.getMediationNetwork instanceof AFh1lSDK ? new AFf1sSDK((AFh1lSDK) this.getMediationNetwork, this.getMonetizationNetwork) : new AFf1rSDK(this.getMediationNetwork, this.getMonetizationNetwork);
        }
        AFe1lSDK aFe1lSDKEquals = this.getMonetizationNetwork.equals();
        aFe1lSDKEquals.getRevenue.execute(aFe1lSDKEquals.new AnonymousClass5(aFf1sSDK));
        this.getMonetizationNetwork.AFKeystoreWrapper();
        if (AFe1zSDK.getCurrencyIso4217Code()) {
            AFe1uSDK revenue = this.getMonetizationNetwork.getRevenue();
            AFh1rSDK aFh1rSDK = this.getMediationNetwork;
            aFh1rSDK.getClass();
            if (AFj1iSDK.getRevenue(revenue.AFAdRevenueData.getRevenue)) {
                AFe1tSDK.Companion companion = AFe1tSDK.INSTANCE;
                AFe1tSDK mediationNetwork = AFe1tSDK.Companion.getMediationNetwork(aFh1rSDK);
                if (mediationNetwork == null) {
                    return;
                }
                revenue.getMonetizationNetwork(mediationNetwork, AFe1uSDK.AnonymousClass3.getMonetizationNetwork);
            }
        }
    }
}
