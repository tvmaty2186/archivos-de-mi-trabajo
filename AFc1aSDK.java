package com.appsflyer.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AFc1aSDK {
    int AFAdRevenueData();

    @Nullable
    String AFAdRevenueData(@NotNull Throwable th, @NotNull String str);

    @NotNull
    List<AFc1cSDK> getCurrencyIso4217Code();

    void getRevenue(int i2, int i3);

    boolean getRevenue();

    boolean getRevenue(@NotNull String... strArr);
}
