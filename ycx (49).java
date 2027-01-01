package com.bytedance.sdk.openadsdk.wwx.zb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.oty.sya;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private List<C0147ycx> sya;
    private String ycx;
    private List<C0147ycx> zb;

    public static ycx zb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ycx ycxVar = new ycx();
            ycxVar.ycx(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    C0147ycx c0147ycxYcx = C0147ycx.ycx(jSONArrayOptJSONArray.optJSONObject(i2));
                    if (c0147ycxYcx != null) {
                        if (c0147ycxYcx.sya == 1) {
                            arrayList.add(c0147ycxYcx);
                        } else if (c0147ycxYcx.sya == 2 && arrayList2.size() < 10) {
                            arrayList2.add(c0147ycxYcx);
                        }
                    }
                }
            }
            ycxVar.ycx(arrayList);
            ycxVar.zb(arrayList2);
            return ycxVar;
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFmw4VG", "a+IsjAK+ZcKyT8RwgxWlJA==", "S+8/hgau", 74);
            return null;
        }
    }

    public List<C0147ycx> sya() {
        return this.sya;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(List<C0147ycx> list) {
        this.zb = list;
    }

    public String ycx() {
        return this.ycx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.wwx.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0147ycx {
        private int sya;
        private String ycx;
        private String zb;

        public static C0147ycx ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0147ycx c0147ycx = new C0147ycx();
            c0147ycx.ycx = jSONObject.optString("url");
            c0147ycx.zb = jSONObject.optString("md5");
            c0147ycx.sya = jSONObject.optInt("type");
            return c0147ycx;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0147ycx)) {
                return this == obj;
            }
            String str2 = this.ycx;
            if (str2 != null) {
                C0147ycx c0147ycx = (C0147ycx) obj;
                if (str2.equals(c0147ycx.ycx) && (str = this.zb) != null && str.equals(c0147ycx.zb)) {
                    return true;
                }
            }
            return false;
        }

        public String ycx() {
            return this.ycx;
        }
    }

    public List<C0147ycx> zb() {
        return this.zb;
    }

    public void zb(List<C0147ycx> list) {
        this.sya = list;
    }
}
