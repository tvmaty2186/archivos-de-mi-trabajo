package com.bytedance.adsdk.ugeno.lud.ycx;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private volatile Map<String, sya> ycx = new HashMap();

    public sya ycx(String str) {
        if (this.ycx.containsKey(str) && this.ycx.get(str) != null) {
            return this.ycx.get(str);
        }
        zb zbVar = new zb();
        this.ycx.put(str, zbVar);
        return zbVar;
    }

    public void ycx(String str, sya syaVar) {
        if (!this.ycx.containsKey(str) || this.ycx.get(str) == null) {
            this.ycx.put(str, syaVar);
        }
    }
}
