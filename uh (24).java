package com.bytedance.adsdk.ycx.zb.zb.ycx;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class uh implements com.bytedance.adsdk.ycx.zb.zb.zb {
    private com.bytedance.adsdk.ycx.zb.zb.ycx sya;
    private com.bytedance.adsdk.ycx.zb.zb.ycx ycx;
    private com.bytedance.adsdk.ycx.zb.zb.ycx zb;

    @Override // com.bytedance.adsdk.ycx.zb.zb.zb
    public void sya(com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar) {
        this.sya = ycxVar;
    }

    public String toString() {
        return zb();
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        Object objYcx = this.ycx.ycx(map);
        if (objYcx == null) {
            return null;
        }
        return ((Boolean) objYcx).booleanValue() ? this.zb.ycx(map) : this.sya.ycx(map);
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public String zb() {
        return this.ycx.zb() + "?" + this.zb.zb() + ":" + this.sya.zb();
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public com.bytedance.adsdk.ycx.zb.dj.lud ycx() {
        return com.bytedance.adsdk.ycx.zb.dj.lt.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.zb
    public void ycx(com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar) {
        this.ycx = ycxVar;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.zb
    public void zb(com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar) {
        this.zb = ycxVar;
    }
}
