package com.bytedance.sdk.openadsdk.wwx;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum dj {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI),
    TYPE_MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    TYPE_UNKNOWN("unknown");

    private String fby;

    dj(String str) {
        this.fby = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.fby;
    }
}
