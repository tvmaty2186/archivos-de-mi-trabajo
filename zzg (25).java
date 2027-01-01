package com.google.ads.interactivemedia.omid.library.adsession;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum zzg {
    CTV("ctv"),
    MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    OTHER("other");

    private final String zzd;

    zzg(String str) {
        this.zzd = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
