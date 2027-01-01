package com.appsflyer.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFh1wSDK extends AFg1gSDK {

    @NotNull
    private final AFc1dSDK getCurrencyIso4217Code;
    private final boolean getMonetizationNetwork;

    public AFh1wSDK(@NotNull AFc1dSDK aFc1dSDK) {
        aFc1dSDK.getClass();
        this.getCurrencyIso4217Code = aFc1dSDK;
        this.getMonetizationNetwork = true;
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void d(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z) {
        aFg1cSDK.getClass();
        str.getClass();
        if (z) {
            this.getCurrencyIso4217Code.copydefault().getRevenue("D", getCurrencyIso4217Code(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void e(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, @NotNull Throwable th, boolean z, boolean z2, boolean z3, boolean z4) {
        aFg1cSDK.getClass();
        str.getClass();
        th.getClass();
        if (z4) {
            this.getCurrencyIso4217Code.copydefault().getRevenue("E", getCurrencyIso4217Code(str, aFg1cSDK));
        }
        if (z4) {
            this.getCurrencyIso4217Code.copydefault().getMediationNetwork(th);
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void force(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str) {
        aFg1cSDK.getClass();
        str.getClass();
        this.getCurrencyIso4217Code.copydefault().getRevenue("F", getCurrencyIso4217Code(str, aFg1cSDK));
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final boolean getShouldExtendMsg() {
        return this.getMonetizationNetwork;
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void i(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z) {
        aFg1cSDK.getClass();
        str.getClass();
        if (z) {
            this.getCurrencyIso4217Code.copydefault().getRevenue("I", getCurrencyIso4217Code(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void v(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z) {
        aFg1cSDK.getClass();
        str.getClass();
        if (z) {
            this.getCurrencyIso4217Code.copydefault().getRevenue("V", getCurrencyIso4217Code(str, aFg1cSDK));
        }
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void w(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, boolean z) {
        aFg1cSDK.getClass();
        str.getClass();
        if (z) {
            this.getCurrencyIso4217Code.copydefault().getRevenue("W", getCurrencyIso4217Code(str, aFg1cSDK));
        }
    }
}
