package com.appsflyer.internal;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1zSDK {

    @NotNull
    final String AFAdRevenueData;
    final int getCurrencyIso4217Code;
    final int getMediationNetwork;
    final int getMonetizationNetwork;
    final int getRevenue;

    public AFg1zSDK(int i2, int i3, int i4, int i5, @NotNull String str) {
        str.getClass();
        this.getCurrencyIso4217Code = i2;
        this.getMonetizationNetwork = i3;
        this.getRevenue = i4;
        this.getMediationNetwork = i5;
        this.AFAdRevenueData = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFg1zSDK)) {
            return false;
        }
        AFg1zSDK aFg1zSDK = (AFg1zSDK) obj;
        return this.getCurrencyIso4217Code == aFg1zSDK.getCurrencyIso4217Code && this.getMonetizationNetwork == aFg1zSDK.getMonetizationNetwork && this.getRevenue == aFg1zSDK.getRevenue && this.getMediationNetwork == aFg1zSDK.getMediationNetwork && Intrinsics.b(this.AFAdRevenueData, aFg1zSDK.AFAdRevenueData);
    }

    public final int hashCode() {
        return this.AFAdRevenueData.hashCode() + ij6.d(this.getMediationNetwork, ij6.d(this.getRevenue, ij6.d(this.getMonetizationNetwork, Integer.hashCode(this.getCurrencyIso4217Code) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        int i2 = this.getCurrencyIso4217Code;
        int i3 = this.getMonetizationNetwork;
        int i4 = this.getRevenue;
        int i5 = this.getMediationNetwork;
        String str = this.AFAdRevenueData;
        StringBuilder sbM = jl5.m(i2, i3, "CmpTcfData(policyVersion=", ", gdprApplies=", ", cmpSdkId=");
        dv9.r(i4, i5, ", cmpSdkVersion=", ", tcString=", sbM);
        return dv9.l(sbM, str, ")");
    }
}
