package com.appsflyer.internal;

import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1uSDK {

    @NotNull
    final List<AFe1mSDK> getCurrencyIso4217Code;

    @NotNull
    final String getMonetizationNetwork;
    final int getRevenue;

    /* JADX WARN: Multi-variable type inference failed */
    public AFc1uSDK(@NotNull String str, @NotNull List<? extends AFe1mSDK> list, int i2) {
        str.getClass();
        list.getClass();
        this.getMonetizationNetwork = str;
        this.getCurrencyIso4217Code = list;
        this.getRevenue = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFc1uSDK)) {
            return false;
        }
        AFc1uSDK aFc1uSDK = (AFc1uSDK) obj;
        return Intrinsics.b(this.getMonetizationNetwork, aFc1uSDK.getMonetizationNetwork) && Intrinsics.b(this.getCurrencyIso4217Code, aFc1uSDK.getCurrencyIso4217Code) && this.getRevenue == aFc1uSDK.getRevenue;
    }

    public final int hashCode() {
        return Integer.hashCode(this.getRevenue) + dv9.a(this.getMonetizationNetwork.hashCode() * 31, 31, this.getCurrencyIso4217Code);
    }

    @NotNull
    public final String toString() {
        String str = this.getMonetizationNetwork;
        List<AFe1mSDK> list = this.getCurrencyIso4217Code;
        int i2 = this.getRevenue;
        StringBuilder sb = new StringBuilder("StorageConfigTypeEntry(cacheDirName=");
        sb.append(str);
        sb.append(", eventTypes=");
        sb.append(list);
        sb.append(", maxCapacity=");
        return js1.k(sb, ")", i2);
    }
}
