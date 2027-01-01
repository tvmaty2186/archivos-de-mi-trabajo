package com.appsflyer.internal;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFh1mSDK extends AFh1rSDK {

    @Nullable
    public final AFe1mSDK copydefault;

    public AFh1mSDK(String str, byte[] bArr, String str2, @Nullable AFe1mSDK aFe1mSDK) {
        super(null, str, Boolean.FALSE);
        this.AFAdRevenueData = str2;
        getMonetizationNetwork(bArr);
        this.copydefault = aFe1mSDK;
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final AFe1mSDK getMonetizationNetwork() {
        AFe1mSDK aFe1mSDK = this.copydefault;
        return aFe1mSDK != null ? aFe1mSDK : AFe1mSDK.CACHED_EVENT;
    }

    @Deprecated
    public AFh1mSDK() {
        this.copydefault = null;
    }
}
