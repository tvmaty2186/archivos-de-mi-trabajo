package com.bytedance.adsdk.ycx.zb.zb.ycx;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc implements com.bytedance.adsdk.ycx.zb.zb.ycx {
    private boolean dj;
    private com.bytedance.adsdk.ycx.zb.ycx.ycx sya;
    private com.bytedance.adsdk.ycx.zb.zb.ycx[] ycx;
    private String zb;

    public jc(String str) {
        this.zb = str;
    }

    public boolean sya() {
        return this.dj;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        com.bytedance.adsdk.ycx.zb.ycx.ycx ycxVar = new com.bytedance.adsdk.ycx.zb.ycx.ycx();
        this.sya = ycxVar;
        ycxVar.ycx(this.zb);
        Object[] objArr = new Object[this.ycx.length];
        int i2 = 0;
        while (true) {
            com.bytedance.adsdk.ycx.zb.zb.ycx[] ycxVarArr = this.ycx;
            if (i2 >= ycxVarArr.length) {
                this.sya.ycx(objArr);
                return com.bytedance.adsdk.ycx.wwx.ycx(this.zb).ycx(map.get("default_key"), objArr);
            }
            com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar2 = ycxVarArr[i2];
            if (ycxVar2 != null) {
                objArr[i2] = ycxVar2.ycx(map);
            }
            i2++;
        }
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public String zb() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.zb);
        sb.append("(");
        com.bytedance.adsdk.ycx.zb.zb.ycx[] ycxVarArr = this.ycx;
        if (ycxVarArr != null && ycxVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                com.bytedance.adsdk.ycx.zb.zb.ycx[] ycxVarArr2 = this.ycx;
                if (i2 >= ycxVarArr2.length) {
                    break;
                }
                sb.append(ycxVarArr2[i2].zb());
                sb.append(",");
                i2++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void ycx(boolean z) {
        this.dj = z;
    }

    public void ycx(com.bytedance.adsdk.ycx.zb.zb.ycx[] ycxVarArr) {
        this.ycx = ycxVarArr;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public com.bytedance.adsdk.ycx.zb.dj.lud ycx() {
        return com.bytedance.adsdk.ycx.zb.dj.zb.METHOD;
    }
}
