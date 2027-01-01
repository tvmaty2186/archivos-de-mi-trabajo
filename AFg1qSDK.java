package com.appsflyer.internal;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFg1qSDK {
    @Nullable
    Long AFAdRevenueData();

    void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK);

    void AFAdRevenueData(@NotNull Map<String, Object> map);

    void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK);

    void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK);

    void getMediationNetwork(@NotNull Map<String, Object> map);

    void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull AFe1mSDK aFe1mSDK);

    void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK);

    void getMonetizationNetwork(@NotNull Map<String, Object> map);

    void getMonetizationNetwork(@NotNull Map<String, Object> map, int i2, int i3);

    long getRevenue();

    void getRevenue(@NotNull AFh1rSDK aFh1rSDK);

    void getRevenue(@NotNull Map<String, Object> map);
}
