package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import com.bytedance.sdk.openadsdk.utils.tru;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry extends jc<JSONObject> {
    public ry(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    public static ry ycx(String str, boolean z, int i2, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("track_url", str);
            jSONObject.putOpt("replace_holder", Boolean.valueOf(z));
            jSONObject.putOpt("track_type", Integer.valueOf(i2));
            jSONObject.putOpt("ad_id", str2);
            ry ryVar = new ry(tru.ycx(), jSONObject);
            ryVar.ycx(1);
            return ryVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.ycx.ycx
    public byte[] dj() {
        String string;
        JSONObject jSONObjectSya = sya();
        if (jSONObjectSya == null || (string = jSONObjectSya.toString()) == null) {
            return null;
        }
        return string.getBytes(StandardCharsets.UTF_8);
    }

    public String ea() {
        JSONObject jSONObjectSya = sya();
        if (jSONObjectSya != null) {
            return jSONObjectSya.optString("ad_id");
        }
        return null;
    }

    public int fby() {
        JSONObject jSONObjectSya = sya();
        if (jSONObjectSya != null) {
            return jSONObjectSya.optInt("track_type");
        }
        return 0;
    }

    public String jc() {
        JSONObject jSONObjectSya = sya();
        if (jSONObjectSya != null) {
            return jSONObjectSya.optString("track_url");
        }
        return null;
    }

    public boolean jw() {
        JSONObject jSONObjectSya = sya();
        if (jSONObjectSya != null) {
            return jSONObjectSya.optBoolean("replace_holder");
        }
        return false;
    }
}
