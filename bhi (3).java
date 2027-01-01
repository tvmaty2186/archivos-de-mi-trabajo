package com.bytedance.sdk.openadsdk.core.model;

import android.content.Intent;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class bhi {
    private int dj;
    private int ea;
    private int fby;
    private String jc;
    private String jw;
    private String lt;
    private String lud;
    private int sya;
    private String ul;
    private String ycx;
    private String zb;

    public static bhi ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        bhi bhiVar = new bhi();
        try {
            bhiVar.lt(jSONObject.optString("market_dpl", ""));
            bhiVar.ul(jSONObject.optString("market_dpl_auto", ""));
            bhiVar.sya(jSONObject.optInt("exec_type", 0));
            bhiVar.dj(jSONObject.optInt("oem_vendor_type", 0));
            bhiVar.dj(jSONObject.optString("market_pkg", ""));
            bhiVar.lud(jSONObject.optString("regex", ""));
            bhiVar.zb(jSONObject.optInt("overlay", 1));
            bhiVar.zb(jSONObject.optString("caller_id", ""));
            bhiVar.sya(jSONObject.optString("ext_map", null));
            bhiVar.ycx(jSONObject.optInt("gp_card", 0));
            bhiVar.ycx(jSONObject.optString("app_pkg", ""));
            return bhiVar;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "WPwolBe5RuKtZ9hZiR2CMXH9Ips=", 175);
            com.bytedance.sdk.component.utils.htf.sya("OemModel", th.getMessage());
            return bhiVar;
        }
    }

    public String dj() {
        return this.lud;
    }

    public JSONObject ea() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.ycx)) {
                jSONObject.put("market_dpl", this.ycx);
            }
            if (!TextUtils.isEmpty(this.zb)) {
                jSONObject.put("market_dpl_auto", this.zb);
            }
            if (!TextUtils.isEmpty(this.lud)) {
                jSONObject.put("market_pkg", this.lud);
            }
            if (!TextUtils.isEmpty(this.ul)) {
                jSONObject.put("app_pkg", this.ul);
            }
            if (!TextUtils.isEmpty(this.lt)) {
                jSONObject.put("regex", this.lt);
            }
            jSONObject.put("exec_type", this.sya);
            jSONObject.put("oem_vendor_type", this.dj);
            jSONObject.put("overlay", this.fby);
            jSONObject.put("gp_card", this.ea);
            if (!TextUtils.isEmpty(this.jw)) {
                jSONObject.put("caller_id", this.jw);
            }
            if (!TextUtils.isEmpty(this.jc)) {
                jSONObject.put("ext_map", this.jc);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "T+EHpiySRsWKT9RJ", 218);
            com.bytedance.sdk.component.utils.htf.sya("OemModel", th.getMessage());
            return null;
        }
    }

    public boolean fby() {
        return this.dj == 2;
    }

    public String jc() {
        return this.sya == 2 ? this.zb : this.ycx;
    }

    public boolean jw() {
        return this.ea == 1;
    }

    public void lt(String str) {
        this.ycx = str;
    }

    public String lud() {
        return this.lt;
    }

    public String sya() {
        return this.jw;
    }

    public boolean ul() {
        return this.dj == 1;
    }

    public int zb() {
        return this.fby;
    }

    public void dj(String str) {
        this.lud = str;
    }

    public int lt() {
        return this.dj;
    }

    public void lud(String str) {
        this.lt = str;
    }

    public void sya(String str) {
        this.jc = str;
    }

    public void zb(int i2) {
        this.fby = i2;
    }

    public void dj(int i2) {
        this.dj = i2;
    }

    public void sya(int i2) {
        this.sya = i2;
    }

    public void zb(String str) {
        this.jw = str;
    }

    public void ul(String str) {
        this.zb = str;
    }

    public void ycx(String str) {
        this.ul = str;
    }

    public void ycx(int i2) {
        this.ea = i2;
    }

    public String ycx() {
        return this.ul;
    }

    public void ycx(Intent intent) {
        if (TextUtils.isEmpty(this.jc)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.jc);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    intent.putExtra(next, (String) obj);
                } else if (obj instanceof Integer) {
                    intent.putExtra(next, (Integer) obj);
                } else if (obj instanceof Boolean) {
                    intent.putExtra(next, (Boolean) obj);
                } else if (obj instanceof Long) {
                    intent.putExtra(next, (Long) obj);
                } else if (obj instanceof Double) {
                    intent.putExtra(next, (Double) obj);
                } else if (obj instanceof Float) {
                    intent.putExtra(next, (Float) obj);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dOsguAy4bMs=", "XechmSqyfcKOXuBUmBmFME/DLIU=", 252);
        }
    }
}
