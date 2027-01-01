package com.iab.omid.library.vungle.adsession;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum DeviceCategory {
    CTV("ctv"),
    MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    OTHER("other");

    private final String deviceCategory;

    DeviceCategory(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
