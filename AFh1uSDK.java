package com.appsflyer.internal;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFh1uSDK {
    void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK);

    void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK);

    void getMediationNetwork();

    void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK);

    boolean getMonetizationNetwork();

    void getRevenue(@NotNull AFf1uSDK aFf1uSDK, @NotNull Function0<Unit> function0);

    boolean getRevenue();

    void t_(@NotNull Intent intent, @NotNull AFa1oSDK aFa1oSDK);
}
