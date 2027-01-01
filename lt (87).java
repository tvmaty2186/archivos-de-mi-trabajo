package com.bytedance.adsdk.ugeno.lud;

import com.crazymaple.im.core.IMMessage;
import com.tapjoy.TJAdUnitConstants;
import defpackage.jl5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt {
    private ycx ycx;
    private List<ycx> zb;
    private boolean sya = false;
    private int dj = 0;

    public static lt ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        ycx ycxVarYcx;
        if (jSONObject == null) {
            return null;
        }
        lt ltVar = new lt();
        Object objOpt = jSONObject.opt(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        ycx ycxVarYcx2 = objOpt instanceof String ? ok.ycx((String) objOpt, jSONObject2) : objOpt instanceof JSONObject ? ok.ycx((JSONObject) objOpt, jSONObject2) : null;
        if (ycxVarYcx2 != null) {
            ltVar.ycx = ycxVarYcx2;
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            Object objOpt2 = jSONArrayOptJSONArray.opt(i2);
            if (objOpt2 instanceof String) {
                ycx ycxVarYcx3 = ok.ycx((String) objOpt2, jSONObject2);
                if (ycxVarYcx3 != null) {
                    arrayList.add(ycxVarYcx3);
                }
            } else if ((objOpt2 instanceof JSONObject) && (ycxVarYcx = ok.ycx((JSONObject) objOpt2, jSONObject2)) != null) {
                arrayList.add(ycxVarYcx);
            }
        }
        ltVar.zb = arrayList;
        if (jSONObject.has("delay")) {
            ltVar.dj = com.bytedance.adsdk.ugeno.fby.sya.ycx(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("delay"), jSONObject2), 0);
        }
        if (jSONObject.has("disable")) {
            ltVar.sya = com.bytedance.adsdk.ugeno.fby.sya.ycx(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("disable"), jSONObject2), false);
        }
        return ltVar;
    }

    public int dj() {
        return this.dj;
    }

    public boolean sya() {
        return this.sya;
    }

    public List<ycx> zb() {
        return this.zb;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private String dj;
        private Map<String, Object> lt;
        private Map<String, Object> lud;
        private String sya = IMMessage.ROUTE_GLOBAL;
        private String ycx;
        private String zb;

        public String dj() {
            return this.ycx;
        }

        public String lud() {
            return this.zb;
        }

        public Map<String, Object> sya() {
            return this.lud;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Action{scheme='");
            sb.append(this.sya);
            sb.append("', name='");
            sb.append(this.dj);
            sb.append("', params=");
            sb.append(this.lud);
            sb.append(", host='");
            sb.append(this.zb);
            sb.append("', origin='");
            sb.append(this.ycx);
            sb.append("', extra=");
            return jl5.l(sb, this.lt, '}');
        }

        public String ycx() {
            return this.sya;
        }

        public String zb() {
            return this.dj;
        }

        public void dj(String str) {
            this.zb = str;
        }

        public void sya(String str) {
            this.ycx = str;
        }

        public void ycx(String str) {
            this.sya = str;
        }

        public void zb(String str) {
            this.dj = str;
        }

        public void ycx(Map<String, Object> map) {
            this.lud = map;
        }

        public void zb(Map<String, Object> map) {
            this.lt = map;
        }
    }

    public ycx ycx() {
        return this.ycx;
    }
}
