package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFk1zSDK implements AFk1xSDK {
    @Override // com.appsflyer.internal.AFk1xSDK
    @NotNull
    public final String getMonetizationNetwork(@NotNull String str) {
        str.getClass();
        return String.format(str, AppsFlyerLib.getInstance().getHostPrefix(), AFa1tSDK.getRevenue().getHostName());
    }
}
