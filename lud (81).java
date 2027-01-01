package com.bytedance.adsdk.zb.sya;

import com.bytedance.adsdk.zb.xkz;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud {
    private static final lud ycx = new lud();
    private final xkz<String, com.bytedance.adsdk.zb.ul> zb = new xkz<>(20);

    public com.bytedance.adsdk.zb.ul ycx(String str) {
        if (str == null) {
            return null;
        }
        return this.zb.ycx(str);
    }

    public static lud ycx() {
        return ycx;
    }

    public void ycx(String str, com.bytedance.adsdk.zb.ul ulVar) {
        if (str == null) {
            return;
        }
        this.zb.ycx(str, ulVar);
    }
}
