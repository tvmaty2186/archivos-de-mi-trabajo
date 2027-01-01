package com.appsflyer.internal;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1zSDK extends AFg1gSDK {

    @NotNull
    private final AFc1dSDK getMonetizationNetwork;

    public AFh1zSDK(@NotNull AFc1dSDK aFc1dSDK) {
        aFc1dSDK.getClass();
        this.getMonetizationNetwork = aFc1dSDK;
    }

    @Override // com.appsflyer.internal.AFg1gSDK
    public final void e(@NotNull AFg1cSDK aFg1cSDK, @NotNull String str, @NotNull Throwable th, boolean z, boolean z2, boolean z3, boolean z4) {
        aFg1cSDK.getClass();
        str.getClass();
        th.getClass();
        if (z3) {
            if (StringsKt.V(str)) {
                str = "missing label";
            }
            this.getMonetizationNetwork.afRDLog().AFAdRevenueData(th, withTag$SDK_prodRelease(str, aFg1cSDK));
        }
    }
}
