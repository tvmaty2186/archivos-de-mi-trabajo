package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    private String ycx;
    private List<String> zb;

    public jc(String str) {
        this.ycx = "";
        this.zb = new ArrayList();
        HashMap<String, Object> map = TextUtils.isEmpty(str) ? new HashMap<>() : ycx(str);
        try {
            this.ycx = (String) map.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) map.get("auto_test_hosts"));
            this.zb = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                this.zb.add(jSONArray.optString(i2));
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "evs5mje5etOtRdNYgA==", "B+cjnBfi", 45);
            com.bytedance.sdk.component.utils.htf.sya("AutoTestModel", e.getMessage());
        }
    }

    private static final HashMap<String, Object> ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value"));
            }
            return map;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "evs5mje5etOtRdNYgA==", "Uf0imzezRMaQ", 71);
            return new HashMap<>();
        }
    }

    public List<String> zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
