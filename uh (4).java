package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class uh {
    public static void ycx() {
        Context contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        if (contextYcx != null && com.bytedance.sdk.component.utils.syc.sya()) {
            String packageName = contextYcx.getPackageName();
            int i2 = contextYcx.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextYcx.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                List<String> listZb = zb();
                for (String str : strArr) {
                    if (str != null) {
                        listZb.remove(str);
                    }
                }
                if (listZb.isEmpty()) {
                    return;
                }
                for (String str2 : listZb) {
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "cuAkgSC0bMSLT8U=", "WOYolgg=", 60);
            }
        }
    }

    private static List<String> zb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
