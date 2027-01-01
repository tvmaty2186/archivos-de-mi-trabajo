package com.bytedance.adsdk.ycx.zb.dj;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum ycx implements lud {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, ycx> dj = new HashMap(128);

    static {
        for (ycx ycxVar : values()) {
            dj.put(ycxVar.name().toLowerCase(), ycxVar);
        }
    }

    public static ycx ycx(String str) {
        return dj.get(str.toLowerCase());
    }
}
