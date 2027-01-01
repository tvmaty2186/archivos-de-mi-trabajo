package com.bytedance.adsdk.ycx.zb.zb.ycx;

import com.tapjoy.TJAdUnitConstants;
import defpackage.gx8;
import defpackage.v10;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul implements com.bytedance.adsdk.ycx.zb.zb.ycx {
    private final Object ycx;

    public ul(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.ycx = Boolean.TRUE;
            return;
        }
        if (str.equalsIgnoreCase(TJAdUnitConstants.String.FALSE)) {
            this.ycx = Boolean.FALSE;
        } else if (str.equalsIgnoreCase("null")) {
            this.ycx = null;
        } else {
            gx8.c();
            throw null;
        }
    }

    public String toString() {
        return v10.f(this.ycx, "]", new StringBuilder("KeywordNode [keywordValue="));
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public Object ycx(Map<String, JSONObject> map) {
        return this.ycx;
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public String zb() {
        Object obj = this.ycx;
        return obj != null ? obj.toString() : "NULL";
    }

    @Override // com.bytedance.adsdk.ycx.zb.zb.ycx
    public com.bytedance.adsdk.ycx.zb.dj.lud ycx() {
        return com.bytedance.adsdk.ycx.zb.dj.lt.CONSTANT;
    }
}
