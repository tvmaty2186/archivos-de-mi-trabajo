package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFb1gSDK {

    @NotNull
    public final String getCurrencyIso4217Code;
    public final int getMonetizationNetwork;

    public AFb1gSDK(int i2, @NotNull String str) {
        str.getClass();
        this.getMonetizationNetwork = i2;
        this.getCurrencyIso4217Code = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFb1gSDK)) {
            return false;
        }
        AFb1gSDK aFb1gSDK = (AFb1gSDK) obj;
        return this.getMonetizationNetwork == aFb1gSDK.getMonetizationNetwork && Intrinsics.b(this.getCurrencyIso4217Code, aFb1gSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        return this.getCurrencyIso4217Code.hashCode() + (Integer.hashCode(this.getMonetizationNetwork) * 31);
    }

    @NotNull
    public final String toString() {
        return "AppSetIdModel(scope=" + this.getMonetizationNetwork + ", id=" + this.getCurrencyIso4217Code + ")";
    }
}
