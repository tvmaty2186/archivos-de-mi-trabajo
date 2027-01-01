package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import defpackage.shb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1sSDK {
    public final List<AFj1qSDK> AFAdRevenueData = new ArrayList();
    public final AFc1dSDK getCurrencyIso4217Code;

    public AFj1sSDK(AFc1dSDK aFc1dSDK) {
        this.getCurrencyIso4217Code = aFc1dSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFAdRevenueData(Runnable runnable) {
        AFj1zSDK aFj1zSDK = new AFj1zSDK(this.getCurrencyIso4217Code.getMonetizationNetwork(), this.getCurrencyIso4217Code.AFAdRevenueData(), AFj1ySDK.FACEBOOK_LITE, runnable, new n(0));
        AFAdRevenueData(aFj1zSDK);
        aFj1zSDK.AFAdRevenueData(this.getCurrencyIso4217Code.AFLogger().getRevenue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void areAllFieldsValid(Runnable runnable) {
        AFj1zSDK aFj1zSDK = new AFj1zSDK(this.getCurrencyIso4217Code.getMonetizationNetwork(), this.getCurrencyIso4217Code.AFAdRevenueData(), AFj1ySDK.INSTAGRAM, runnable, new m(this, runnable, 2));
        AFAdRevenueData(aFj1zSDK);
        aFj1zSDK.AFAdRevenueData(this.getCurrencyIso4217Code.AFLogger().getRevenue);
    }

    public final void getCurrencyIso4217Code(Runnable runnable) {
        AFAdRevenueData(new AFj1zSDK(this.getCurrencyIso4217Code.getMonetizationNetwork(), this.getCurrencyIso4217Code.AFAdRevenueData(), AFj1ySDK.FACEBOOK, runnable, new m(this, runnable, 0)));
    }

    public final boolean getMediationNetwork() {
        Iterator<AFj1qSDK> it = this.AFAdRevenueData.iterator();
        while (it.hasNext()) {
            if (it.next().component2 == AFj1qSDK.AFa1ySDK.STARTED) {
                return false;
            }
        }
        return true;
    }

    public final boolean getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        int iAFAdRevenueData = this.getCurrencyIso4217Code.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0);
        return (!this.getCurrencyIso4217Code.component1().getMonetizationNetwork(AppsFlyerProperties.NEW_REFERRER_SENT, false) && iAFAdRevenueData == 1) || (iAFAdRevenueData == 1 && !(aFh1rSDK instanceof AFh1kSDK));
    }

    public final AFi1aSDK getRevenue(Runnable runnable) {
        return new AFi1aSDK(new m(this, runnable, 3), this.getCurrencyIso4217Code.AFAdRevenueData(), this.getCurrencyIso4217Code.getMonetizationNetwork());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMediationNetwork(Runnable runnable) {
        this.getCurrencyIso4217Code.AFAdRevenueData().execute(new m(this, runnable, 1));
    }

    @NonNull
    public final synchronized AFj1qSDK[] getCurrencyIso4217Code() {
        return (AFj1qSDK[]) this.AFAdRevenueData.toArray(new AFj1qSDK[0]);
    }

    public final Runnable AFAdRevenueData(AFi1aSDK aFi1aSDK, Runnable runnable) {
        return new shb(this, 10, aFi1aSDK, runnable);
    }

    public final boolean AFAdRevenueData() {
        return this.getCurrencyIso4217Code.getMonetizationNetwork().getCurrencyIso4217Code("AF_PREINSTALL_DISABLED");
    }

    public final synchronized void AFAdRevenueData(AFj1qSDK aFj1qSDK) {
        this.AFAdRevenueData.add(aFj1qSDK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMonetizationNetwork(Runnable runnable) {
        try {
            if (getMonetizationNetwork(new AFh1kSDK())) {
                runnable.run();
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getMonetizationNetwork() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMonetizationNetwork(AFi1aSDK aFi1aSDK, Runnable runnable) {
        AFc1qSDK aFc1qSDKComponent1 = this.getCurrencyIso4217Code.component1();
        int iAFAdRevenueData = this.getCurrencyIso4217Code.getMonetizationNetwork().getMediationNetwork.AFAdRevenueData("appsFlyerCount", 0);
        boolean monetizationNetwork = aFc1qSDKComponent1.getMonetizationNetwork(AppsFlyerProperties.NEW_REFERRER_SENT, false);
        boolean z = aFi1aSDK.component2 == AFj1qSDK.AFa1ySDK.NOT_STARTED;
        if (iAFAdRevenueData == 1) {
            if (z || monetizationNetwork) {
                runnable.run();
            }
        }
    }
}
