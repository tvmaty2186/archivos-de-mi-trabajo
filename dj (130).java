package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private static Map<String, zb> ycx = new HashMap();

    public static void ycx(List<zb> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (zb zbVar : list) {
            if (zbVar != null) {
                ycx.put(zbVar.ycx(), zbVar);
            }
        }
    }

    public static zb ycx(String str) {
        return ycx.get(str);
    }
}
