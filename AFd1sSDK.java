package com.appsflyer.internal;

import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFd1sSDK {
    public static boolean getMediationNetwork(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        int mediationNetwork = AFj1aSDK.getMediationNetwork(str);
        int mediationNetwork2 = AFj1aSDK.getMediationNetwork(str2);
        Pair<Integer, Integer> currencyIso4217Code = AFd1rSDK.getCurrencyIso4217Code(str2);
        Pair<Integer, Integer> mediationNetwork3 = AFd1rSDK.getMediationNetwork(str2);
        if (mediationNetwork2 != -1 && currencyIso4217Code == null) {
            return mediationNetwork2 == mediationNetwork;
        }
        if (mediationNetwork3 != null) {
            return mediationNetwork3.getFirst().intValue() <= mediationNetwork && mediationNetwork <= mediationNetwork3.getSecond().intValue();
        }
        return currencyIso4217Code != null && currencyIso4217Code.getFirst().intValue() <= mediationNetwork && mediationNetwork <= currencyIso4217Code.getSecond().intValue();
    }
}
