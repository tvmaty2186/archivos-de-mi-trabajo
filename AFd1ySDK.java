package com.appsflyer.internal;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFd1ySDK implements AFd1xSDK {

    @NotNull
    private final AFc1aSDK getCurrencyIso4217Code;

    public AFd1ySDK(@NotNull AFc1aSDK aFc1aSDK) {
        aFc1aSDK.getClass();
        this.getCurrencyIso4217Code = aFc1aSDK;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue(@NotNull byte[] bArr, @Nullable Map<String, String> map, int i2) {
        bArr.getClass();
        if (new AFd1wSDK(bArr, map, 2000).getRevenue()) {
            this.getCurrencyIso4217Code.getRevenue();
        }
    }
}
