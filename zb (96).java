package com.bytedance.sdk.openadsdk.core.xkz;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya {
    private long ea;
    private long jc;

    public zb(int i2, int i3, long j, long j2, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar, String str, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list2, String str2) {
        super(i2, i3, enumC0124ycx, zbVar, str, list, list2, str2);
        this.jc = j;
        this.ea = j2;
        this.jw = "icon_click";
    }

    public static zb ycx(JSONObject jSONObject) {
        sya syaVarZb = sya.zb(jSONObject);
        if (syaVarZb == null) {
            return null;
        }
        return new zb(syaVarZb.ycx, syaVarZb.zb, jSONObject.optLong("offset", -1L), jSONObject.optLong("duration", -1L), syaVarZb.sya, syaVarZb.dj, syaVarZb.lud, syaVarZb.lt, syaVarZb.ul, syaVarZb.fby);
    }
}
