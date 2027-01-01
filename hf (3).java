package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class hf {
    public static String ycx(Context context) {
        int iYcx = com.bytedance.sdk.component.utils.hf.ycx(context, 0L);
        if (iYcx == 2) {
            return "2g";
        }
        if (iYcx == 3) {
            return "3g";
        }
        if (iYcx == 4) {
            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
        }
        if (iYcx != 5) {
            return iYcx != 6 ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : "5g";
        }
        return "4g";
    }
}
