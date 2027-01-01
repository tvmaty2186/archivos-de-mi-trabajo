package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFc1dSDK {
    @NonNull
    ExecutorService AFAdRevenueData();

    @NonNull
    AFf1gSDK AFInAppEventParameterName();

    @NonNull
    AFc1vSDK AFInAppEventType();

    @NonNull
    AFe1zSDK AFKeystoreWrapper();

    @NonNull
    AFc1iSDK AFLogger();

    @NonNull
    AFg1bSDK afDebugLog();

    @NonNull
    AFc1kSDK afErrorLog();

    @NonNull
    AFa1gSDK afErrorLogForExcManagerOnly();

    @NonNull
    AFb1bSDK afInfoLog();

    @NonNull
    AFd1vSDK afRDLog();

    @Nullable
    AFh1uSDK afVerboseLog();

    @NonNull
    AFb1hSDK afWarnLog();

    @NonNull
    AFh1vSDK areAllFieldsValid();

    @NonNull
    AFc1qSDK component1();

    @NonNull
    AFg1qSDK component2();

    @NonNull
    AFf1oSDK component3();

    @NonNull
    PurchaseHandler component4();

    @NonNull
    AFj1lSDK copy();

    @NonNull
    AFd1pSDK copydefault();

    @NonNull
    AFi1lSDK d();

    @NonNull
    AFi1kSDK e();

    @NonNull
    AFe1lSDK equals();

    @NonNull
    AFf1dSDK force();

    @NonNull
    ScheduledExecutorService getCurrencyIso4217Code();

    @NonNull
    AFd1oSDK getMediationNetwork();

    @NonNull
    AFc1pSDK getMonetizationNetwork();

    @NonNull
    AFe1uSDK getRevenue();

    @NonNull
    AFa1oSDK i();

    @NonNull
    AFj1sSDK registerClient();

    @NonNull
    AFi1tSDK unregisterClient();

    @Nullable
    AFi1fSDK v();

    @NonNull
    AFa1aSDK w();
}
