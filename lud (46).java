package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private ArrayList<ycx> ycx;
    private dj zb;

    public lud(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            ycx ycxVar = new ycx(jSONArray.optJSONObject(i2));
            if (this.ycx == null) {
                this.ycx = new ArrayList<>();
            }
            this.ycx.add(ycxVar);
        }
    }

    public static boolean ycx(tn tnVar) {
        if (tnVar == null || tnVar.aeu()) {
            return false;
        }
        int iAn = tnVar.an();
        int iPk = tnVar.pk();
        return (iAn == 3 || iAn == 7 || iAn == 8) && (iPk == 5 || iPk == 15 || iPk == 50);
    }

    public boolean sya() {
        ArrayList<ycx> arrayList = this.ycx;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    @Nullable
    public dj zb() {
        if (this.zb == null) {
            this.zb = new dj();
            ArrayList<ycx> arrayList = this.ycx;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    ycx ycxVar = arrayList.get(i2);
                    i2++;
                    ycx ycxVar2 = ycxVar;
                    com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx = ycxVar2.ycx();
                    Set<com.bytedance.sdk.openadsdk.core.xkz.jc> setZb = ycxVar2.zb();
                    if (djVarYcx != null) {
                        this.zb.ycx().ycx(djVarYcx);
                    }
                    if (setZb != null) {
                        this.zb.zb().addAll(setZb);
                    }
                }
            }
        }
        return this.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private Set<com.bytedance.sdk.openadsdk.core.xkz.jc> dj;
        private com.bytedance.sdk.openadsdk.core.xkz.dj sya;
        private final String ycx;
        private final String zb;

        public ycx(JSONObject jSONObject) {
            this.ycx = jSONObject.optString("vast_url");
            this.zb = jSONObject.optString("vast_content");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoTrackers");
            if (jSONObjectOptJSONObject != null) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVar = new com.bytedance.sdk.openadsdk.core.xkz.dj();
                this.sya = djVar;
                djVar.ycx(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("viewabilityVendor");
            if (jSONArrayOptJSONArray != null) {
                this.dj = com.bytedance.sdk.openadsdk.core.xkz.jc.ycx(jSONArrayOptJSONArray);
            }
        }

        public String dj() {
            return this.zb;
        }

        public String sya() {
            return this.ycx;
        }

        public com.bytedance.sdk.openadsdk.core.xkz.dj ycx() {
            return this.sya;
        }

        public Set<com.bytedance.sdk.openadsdk.core.xkz.jc> zb() {
            return this.dj;
        }

        public void ycx(com.bytedance.sdk.openadsdk.core.xkz.dj djVar) {
            this.sya = djVar;
        }

        public void ycx(Set<com.bytedance.sdk.openadsdk.core.xkz.jc> set) {
            this.dj = set;
        }
    }

    public ArrayList<ycx> ycx() {
        return this.ycx;
    }
}
