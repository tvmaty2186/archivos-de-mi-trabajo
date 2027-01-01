package com.appsflyer.internal;

import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFi1hSDK {
    public final long AFAdRevenueData;

    @Nullable
    public final String getCurrencyIso4217Code;

    @Nullable
    public final String getMonetizationNetwork;
    public final long getRevenue;

    public AFi1hSDK(long j, long j2, @Nullable String str, @Nullable String str2) {
        this.getRevenue = j;
        this.AFAdRevenueData = j2;
        this.getMonetizationNetwork = str;
        this.getCurrencyIso4217Code = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFi1hSDK)) {
            return false;
        }
        AFi1hSDK aFi1hSDK = (AFi1hSDK) obj;
        return this.getRevenue == aFi1hSDK.getRevenue && this.AFAdRevenueData == aFi1hSDK.AFAdRevenueData && Intrinsics.b(this.getMonetizationNetwork, aFi1hSDK.getMonetizationNetwork) && Intrinsics.b(this.getCurrencyIso4217Code, aFi1hSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        int iC = y02.c(Long.hashCode(this.getRevenue) * 31, 31, this.AFAdRevenueData);
        String str = this.getMonetizationNetwork;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.getCurrencyIso4217Code;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        long j = this.getRevenue;
        long j2 = this.AFAdRevenueData;
        String str = this.getMonetizationNetwork;
        String str2 = this.getCurrencyIso4217Code;
        StringBuilder sbR = ij6.r(j, "PlayIntegrityApiData(piaTimestamp=", ", ttrMillis=");
        qub.w(sbR, j2, ", piaToken=", str);
        return ij6.q(sbR, ", errorCode=", str2, ")");
    }
}
