package com.appsflyer.internal;

import defpackage.jl5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFe1vSDK {

    @NotNull
    final String AFAdRevenueData;

    @NotNull
    final String getMonetizationNetwork;

    public AFe1vSDK(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.AFAdRevenueData = str;
        this.getMonetizationNetwork = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFe1vSDK)) {
            return false;
        }
        AFe1vSDK aFe1vSDK = (AFe1vSDK) obj;
        return Intrinsics.b(this.AFAdRevenueData, aFe1vSDK.AFAdRevenueData) && Intrinsics.b(this.getMonetizationNetwork, aFe1vSDK.getMonetizationNetwork);
    }

    public final int hashCode() {
        return this.getMonetizationNetwork.hashCode() + (this.AFAdRevenueData.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return jl5.i("HostConfig(prefix=", this.AFAdRevenueData, ", host=", this.getMonetizationNetwork, ")");
    }
}
