package com.bytedance.sdk.openadsdk.ok.ycx;

import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("endcardDynamicCreatives", "multiOpenCovert", "speedVideoOrTimer", "openPlayable", "skipToNextAd"));
    private final kgy zb;

    public ok(kgy kgyVar) {
        this.zb = kgyVar;
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        if ("endcardDynamicCreatives".equals(str)) {
            return this.zb.ea(jSONObject);
        }
        if ("multiOpenCovert".equals(str)) {
            this.zb.ok(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(str)) {
            this.zb.ycx(jSONObject, str);
            return null;
        }
        if ("speedVideoOrTimer".equals(str)) {
            return this.zb.jc(jSONObject);
        }
        if ("openPlayable".equals(str)) {
            return this.zb.jw(jSONObject);
        }
        return null;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx(ycx, new ok(kgyVar));
    }
}
