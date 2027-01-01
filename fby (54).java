package com.bytedance.adsdk.ycx;

import java.math.BigDecimal;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby implements xkz {
    @Override // com.bytedance.adsdk.ycx.xkz
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public String ycx(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null) {
            return "";
        }
        try {
            if (objArr.length < 2) {
                return "";
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            return (((obj instanceof String) || (obj instanceof Number)) && (obj2 instanceof String)) ? com.bytedance.adsdk.ugeno.sya.zb.ycx(new BigDecimal(String.valueOf(obj)), (String) obj2, Locale.getDefault(), 2, 1, 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
