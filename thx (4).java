package com.bytedance.sdk.openadsdk.ok.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class thx extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("sendStatsLog", "callBackToPublisher", "trackVideoStateWithOmSdk", "commitDislike", "responseHeartBeat", "trackUrl", "postVideoState", "renderLandingPage", "changeLpClickable", "closeLandingPage"));
    private com.bytedance.sdk.openadsdk.core.model.tn dj;
    private final kgy sya;
    private boolean zb = false;

    public thx(kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        this.sya = kgyVar;
        this.dj = tnVar;
    }

    private void dj(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        float fOptDouble = (float) jSONObject.optDouble("percent");
        jSONObject.optInt("current");
        jSONObject.optInt("duration");
        jSONObject.optInt("play_count");
        com.bytedance.sdk.openadsdk.core.model.tn tnVarYcx = this.sya.ycx(this.dj, jSONObject);
        if (this.zb || fOptDouble < 0.3f || tnVarYcx == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoPercent30", tnVarYcx);
        this.zb = true;
    }

    private void fby(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.sya.lud(jSONObject.optInt("type"));
    }

    private void jw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        final String strOptString = jSONObject.optString("type");
        int iOptInt = jSONObject.optInt("isRealTime");
        jSONObject.optInt("defaultRate");
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext");
        com.bytedance.sdk.openadsdk.dy.dj.ycx(strOptString, iOptInt == 1, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.thx.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject2 = jSONObjectOptJSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx(strOptString).zb(jSONObject2.toString());
            }
        });
    }

    private void lt(JSONObject jSONObject) {
        if (jSONObject == null || TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.ry.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()))) {
            return;
        }
        int iOptInt = jSONObject.optInt("type");
        List<String> listYcx = ycx(jSONObject.optJSONArray("urls"));
        String strOptString = jSONObject.optString("ad_id");
        if (iOptInt == 1) {
            com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(com.bytedance.sdk.openadsdk.oty.ycx.ycx(listYcx, true), 1, strOptString);
        } else if (iOptInt == 2) {
            com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(com.bytedance.sdk.openadsdk.oty.ycx.ycx(listYcx, true), 2, strOptString);
        }
    }

    private void lud(JSONObject jSONObject) {
        FilterWord filterWordZb;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filter_words");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && (filterWordZb = com.bytedance.sdk.openadsdk.core.zb.zb(jSONObjectOptJSONObject)) != null) {
                    arrayList.add(filterWordZb);
                }
            }
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVarYcx = this.sya.ycx(this.dj, jSONObject);
        String strOptString = jSONObject.optString("dislike_source");
        String strOptString2 = jSONObject.optString("suggestion");
        String strPks = tnVarYcx != null ? tnVarYcx.pks() : "";
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.dj;
        com.bytedance.sdk.openadsdk.sya.zb.ycx().ycx(strPks, arrayList, tnVar != null ? tnVar.ry(true) : null, strOptString2, strOptString);
    }

    private void sya(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.sya.ycx(com.bytedance.sdk.openadsdk.component.reward.sya.ycx.dj.zb(jSONObject));
    }

    private void ul(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.sya.ycx(jSONObject.optInt("state"), jSONObject);
    }

    private void zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.sya.ul(jSONObject.optString("url"));
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    public JSONObject ycx(String str, JSONObject jSONObject, com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        str.getClass();
        switch (str) {
            case "responseHeartBeat":
                this.sya.tn();
                jSONObject2.put("success", true);
                break;
            case "commitDislike":
                lud(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "closeLandingPage":
                zb(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "renderLandingPage":
                sya(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "trackVideoStateWithOmSdk":
                ul(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "callBackToPublisher":
                fby(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "changeLpClickable":
                ycx(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "postVideoState":
                dj(jSONObject);
                jSONObject2.put("success", true);
                break;
            case "trackUrl":
                lt(jSONObject);
                break;
            case "sendStatsLog":
                jw(jSONObject);
                jSONObject2.put("success", true);
                break;
        }
        return jSONObject2;
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        sycVar.ycx(ycx, new thx(kgyVar, tnVar));
    }

    private void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("lpClickable", true);
        this.sya.ycx(jSONObject.optString("sessionID"), zOptBoolean);
    }

    private List<String> ycx(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add(jSONArray.optString(i2));
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }
}
