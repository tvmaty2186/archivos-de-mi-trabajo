package com.appsflyer.internal;

import android.content.pm.PackageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFd1pSDK {
    void AFAdRevenueData();

    void AFAdRevenueData(@NotNull String str, @NotNull String... strArr);

    boolean component3();

    void getCurrencyIso4217Code();

    void getCurrencyIso4217Code(@Nullable String str, @NotNull String str2);

    void getMediationNetwork(@NotNull Throwable th);

    boolean getMediationNetwork();

    void getMonetizationNetwork();

    void getMonetizationNetwork(@NotNull String str, int i2, @NotNull String str2);

    void getRevenue();

    void getRevenue(@NotNull String str, @NotNull String str2);

    void q_(@Nullable String str, @Nullable PackageManager packageManager);
}
