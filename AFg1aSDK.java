package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFg1aSDK implements AFg1bSDK {

    @Nullable
    private AFh1wSDK AFAdRevenueData;

    @NotNull
    private final AFc1dSDK getCurrencyIso4217Code;

    @Nullable
    private AFg1fSDK getMediationNetwork;

    @Nullable
    private AFh1zSDK getMonetizationNetwork;

    public AFg1aSDK(@NotNull AFc1dSDK aFc1dSDK) {
        aFc1dSDK.getClass();
        this.getCurrencyIso4217Code = aFc1dSDK;
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void AFAdRevenueData() {
        AFh1wSDK aFh1wSDK = this.AFAdRevenueData;
        if (aFh1wSDK != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1gSDK.v$default(aFLogger, AFg1cSDK.RD, "Releasing Proxy Manager Client", false, 4, null);
            aFLogger.unregisterClient(aFh1wSDK);
            this.AFAdRevenueData = null;
        }
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void component2() {
        AFLogger aFLogger = AFLogger.INSTANCE;
        if (this.getMediationNetwork == null) {
            this.getMediationNetwork = new AFg1fSDK();
        }
        AFg1fSDK aFg1fSDK = this.getMediationNetwork;
        aFg1fSDK.getClass();
        aFLogger.registerClient(aFg1fSDK);
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void getCurrencyIso4217Code() {
        AFLogger aFLogger = AFLogger.INSTANCE;
        if (this.getMonetizationNetwork == null) {
            this.getMonetizationNetwork = new AFh1zSDK(this.getCurrencyIso4217Code);
        }
        AFh1zSDK aFh1zSDK = this.getMonetizationNetwork;
        aFh1zSDK.getClass();
        aFLogger.registerClient(aFh1zSDK);
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void getMediationNetwork() {
        AFg1fSDK aFg1fSDK = this.getMediationNetwork;
        if (aFg1fSDK != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1gSDK.v$default(aFLogger, AFg1cSDK.RD, "Releasing Proxy Manager Client", false, 4, null);
            aFLogger.unregisterClient(aFg1fSDK);
            this.getMediationNetwork = null;
        }
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void getMonetizationNetwork() {
        AFh1zSDK aFh1zSDK = this.getMonetizationNetwork;
        if (aFh1zSDK != null) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1gSDK.v$default(aFLogger, AFg1cSDK.EXCEPTION_MANAGER, "Releasing Exception Manager Client", false, 4, null);
            aFLogger.unregisterClient(aFh1zSDK);
            this.getMonetizationNetwork = null;
        }
    }

    @Override // com.appsflyer.internal.AFg1bSDK
    public final void getRevenue() {
        AFLogger aFLogger = AFLogger.INSTANCE;
        if (this.AFAdRevenueData == null) {
            this.AFAdRevenueData = new AFh1wSDK(this.getCurrencyIso4217Code);
        }
        AFh1wSDK aFh1wSDK = this.AFAdRevenueData;
        aFh1wSDK.getClass();
        aFLogger.registerClient(aFh1wSDK);
    }
}
