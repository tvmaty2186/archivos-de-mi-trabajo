package com.bytedance.sdk.openadsdk.oty.zb;

import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private final float sya;
    private final int ycx;
    private final int zb;

    public ycx(int i2, int i3, float f) {
        this.ycx = i2;
        this.zb = i3;
        this.sya = f;
    }

    public static JSONObject ycx(ycx ycxVar) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TJAdUnitConstants.String.WIDTH, ycxVar.ycx);
        jSONObject.put(TJAdUnitConstants.String.HEIGHT, ycxVar.zb);
        jSONObject.put("alpha", ycxVar.sya);
        return jSONObject;
    }
}
