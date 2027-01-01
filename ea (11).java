package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea extends com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject> {
    private final kgy ycx;
    private String zb;

    public ea(kgy kgyVar, String str) {
        this.ycx = kgyVar;
        this.zb = str;
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        if ("endcardDynamicCreatives".equals(this.zb)) {
            return this.ycx.ea(jSONObject);
        }
        if ("multiOpenCovert".equals(this.zb)) {
            this.ycx.ok(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(this.zb)) {
            this.ycx.ycx(jSONObject, this.zb);
            return null;
        }
        if ("speedVideoOrTimer".equals(this.zb)) {
            return this.ycx.jc(jSONObject);
        }
        if ("openPlayable".equals(this.zb)) {
            return this.ycx.jw(jSONObject);
        }
        return null;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx("endcardDynamicCreatives", new ea(kgyVar, "endcardDynamicCreatives"));
        sycVar.ycx("multiOpenCovert", new ea(kgyVar, "multiOpenCovert"));
        sycVar.ycx("skipToNextAd", new ea(kgyVar, "skipToNextAd"));
        sycVar.ycx("speedVideoOrTimer", new ea(kgyVar, "speedVideoOrTimer"));
        sycVar.ycx("openPlayable", new ea(kgyVar, "openPlayable"));
    }
}
