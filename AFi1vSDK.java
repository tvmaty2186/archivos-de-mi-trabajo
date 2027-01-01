package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFi1vSDK {
    public final long AFAdRevenueData;

    @Nullable
    public final AFi1ySDK component2;

    @Nullable
    public final Throwable component3;

    @Nullable
    public final String component4;

    @Nullable
    public final String getCurrencyIso4217Code;

    @NonNull
    public final String getMediationNetwork;
    public final long getMonetizationNetwork;
    public final int getRevenue;

    public AFi1vSDK(@Nullable String str, @NonNull String str2, long j, long j2, int i2, @Nullable AFi1ySDK aFi1ySDK, @Nullable String str3, Throwable th) {
        this.getCurrencyIso4217Code = str;
        this.getMediationNetwork = str2;
        this.AFAdRevenueData = j;
        this.getMonetizationNetwork = j2;
        this.getRevenue = i2;
        this.component2 = aFi1ySDK;
        this.component4 = str3;
        this.component3 = th;
    }
}
