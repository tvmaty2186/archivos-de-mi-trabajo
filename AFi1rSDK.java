package com.appsflyer.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFi1rSDK {
    private final boolean AFAdRevenueData;

    @NotNull
    public final String getCurrencyIso4217Code;

    @Nullable
    public final String getMonetizationNetwork;

    @Nullable
    public final String getRevenue;

    public AFi1rSDK(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
        str.getClass();
        this.getCurrencyIso4217Code = str;
        this.getMonetizationNetwork = str2;
        this.getRevenue = str3;
        this.AFAdRevenueData = z;
    }

    public final boolean getRevenue() {
        return this.AFAdRevenueData;
    }
}
