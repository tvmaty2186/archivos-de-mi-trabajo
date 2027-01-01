package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import android.os.SystemClock;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw extends jc<JSONObject> {
    private static final AtomicInteger ycx = new AtomicInteger(0);
    private com.bytedance.sdk.openadsdk.dj.ycx zb;

    public jw(final com.bytedance.sdk.openadsdk.dj.ycx ycxVar) {
        super(ycxVar.ycx, (com.bytedance.ycx.ycx.InterfaceC0155ycx) new com.bytedance.ycx.ycx.InterfaceC0155ycx<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.jw.1
            final int ycx = jw.ycx.getAndAdd(1);
            final long zb = SystemClock.elapsedRealtime();

            @Override // com.bytedance.ycx.ycx.InterfaceC0155ycx
            /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
            public JSONObject ycx() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObjectDj = ycxVar.dj();
                    Iterator<String> itKeys = jSONObjectDj.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.putOpt(next, jSONObjectDj.opt(next));
                    }
                    String strOptString = jSONObject.optString("ad_extra_data", null);
                    JSONObject jSONObject2 = TextUtils.isEmpty(strOptString) ? new JSONObject() : new JSONObject(strOptString);
                    String strOptString2 = jSONObject2.optString("pag_json_data");
                    JSONObject jSONObject3 = TextUtils.isEmpty(strOptString2) ? new JSONObject() : new JSONObject(strOptString2);
                    jSONObject3.putOpt("_nl", 1);
                    jSONObject3.putOpt("_ei", Integer.valueOf(this.ycx));
                    jSONObject3.putOpt("_reqc", 0);
                    jSONObject3.putOpt("_c_t_s", Long.valueOf(SystemClock.elapsedRealtime() - this.zb));
                    if (lt.zb()) {
                        jSONObject3.put("_ad_staging_flag", 3);
                    }
                    jSONObject2.putOpt("pag_json_data", jSONObject3.toString());
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    return jSONObject;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        ycx(ycxVar.fby() ? 1 : 0);
        this.zb = ycxVar;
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

    public String fby() {
        com.bytedance.sdk.openadsdk.dj.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            return ycxVar.lt();
        }
        return null;
    }

    @Override // com.bytedance.ycx.ycx
    public String toString() {
        com.bytedance.sdk.openadsdk.dj.ycx ycxVar = this.zb;
        return ycxVar != null ? ycxVar.lt() : super.toString();
    }

    public jw(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }
}
