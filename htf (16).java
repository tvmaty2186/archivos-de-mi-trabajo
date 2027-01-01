package com.bytedance.adsdk.zb;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class htf {
    private final Map<String, String> ycx;
    private boolean zb;

    public String ycx(String str, String str2) {
        return ycx(str2);
    }

    public final String zb(String str, String str2) {
        if (this.zb && this.ycx.containsKey(str2)) {
            return this.ycx.get(str2);
        }
        String strYcx = ycx(str, str2);
        if (this.zb) {
            this.ycx.put(str2, strYcx);
        }
        return strYcx;
    }

    public String ycx(String str) {
        return str;
    }
}
