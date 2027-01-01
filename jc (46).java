package com.bytedance.adsdk.ugeno.lud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc {
    private static Map<String, ul> ycx = new HashMap();

    public static void ycx(List<ul> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (ul ulVar : list) {
            if (ulVar != null) {
                ycx.put(ulVar.ycx(), ulVar);
            }
        }
    }

    public static ul ycx(String str) {
        return ycx.get(str);
    }
}
