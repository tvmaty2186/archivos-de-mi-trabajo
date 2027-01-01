package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFb1aSDK implements AFb1bSDK {

    @NotNull
    private final AFa1oSDK AFAdRevenueData;

    @NotNull
    private final ScheduledExecutorService getCurrencyIso4217Code;

    @NotNull
    private final AFi1kSDK getMonetizationNetwork;

    @Nullable
    private AFb1lSDK getRevenue;

    public AFb1aSDK(@NotNull ScheduledExecutorService scheduledExecutorService, @NotNull AFa1oSDK aFa1oSDK, @NotNull AFi1kSDK aFi1kSDK) {
        scheduledExecutorService.getClass();
        aFa1oSDK.getClass();
        aFi1kSDK.getClass();
        this.getCurrencyIso4217Code = scheduledExecutorService;
        this.AFAdRevenueData = aFa1oSDK;
        this.getMonetizationNetwork = aFi1kSDK;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final boolean getCurrencyIso4217Code() {
        return this.getRevenue != null;
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void getMediationNetwork(@NotNull Context context, @NotNull AFb1bSDK.AFa1zSDK aFa1zSDK) {
        context.getClass();
        aFa1zSDK.getClass();
        context.getClass();
        if (this.getRevenue != null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.getRevenue);
        }
        this.getRevenue = null;
        AFb1lSDK aFb1lSDK = new AFb1lSDK(this.getCurrencyIso4217Code, this.AFAdRevenueData, this.getMonetizationNetwork, aFa1zSDK);
        this.getRevenue = aFb1lSDK;
        if (context instanceof Activity) {
            aFb1lSDK.onActivityResumed((Activity) context);
        }
        Application applicationN_ = AFj1iSDK.N_(context);
        if (applicationN_ != null) {
            applicationN_.registerActivityLifecycleCallbacks(this.getRevenue);
        }
    }

    @Override // com.appsflyer.internal.AFb1bSDK
    public final void getMonetizationNetwork() {
        AFb1bSDK.AFa1zSDK aFa1zSDK;
        AFb1lSDK aFb1lSDK = this.getRevenue;
        if (aFb1lSDK == null || (aFa1zSDK = aFb1lSDK.getCurrencyIso4217Code) == null) {
            return;
        }
        aFa1zSDK.getRevenue();
    }
}
