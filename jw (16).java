package com.bytedance.sdk.openadsdk.dj.ycx;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw implements com.bytedance.sdk.openadsdk.dy.zb {
    private final com.bytedance.sdk.component.lt.ycx.lt.dj ycx;
    private final boolean zb;

    public jw(boolean z, com.bytedance.sdk.component.lt.ycx.lt.dj djVar) {
        this.ycx = djVar;
        this.zb = z;
    }

    @Override // com.bytedance.sdk.openadsdk.dy.zb
    @Nullable
    public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
        int i2;
        if (this.ycx == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.zb);
        jSONObject.put("url", this.ycx.zb());
        int iDj = this.ycx.dj();
        if (iDj <= 0) {
            iDj = 0;
        }
        jSONObject.put("retry_times", iDj);
        jSONObject.put("ad_id", this.ycx.lt());
        jSONObject.put("track_type", this.ycx.lud());
        if (!this.zb) {
            i2 = 4;
        } else if (this.ycx.jc()) {
            i2 = 3;
        } else {
            i2 = this.ycx.dj() <= 0 ? 1 : 2;
        }
        jSONObject.put("upload_scene", i2);
        String strUl = this.ycx.ul();
        if (!TextUtils.isEmpty(strUl)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : strUl.split(",")) {
                jSONArray.put(str);
            }
            jSONObject.put("error_code", jSONArray);
        }
        String strJw = this.ycx.jw();
        if (!TextUtils.isEmpty(strJw)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : strJw.split(",")) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        jSONObject.put("use_new_upload", this.ycx.ok());
        return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("track_link_result").zb(jSONObject.toString());
    }
}
