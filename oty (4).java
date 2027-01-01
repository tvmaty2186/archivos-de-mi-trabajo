package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class oty {
    private int dj;
    private boolean ea;
    private String jw;
    private int lt;
    private int lud;
    private JSONObject ok;
    private xz pmi;
    private int ry;
    private int sya;
    private zb uh;
    private JSONObject ul;
    private int xkz;
    private int ycx;
    private int zb = 10;
    private int fby = 1;
    private ycx jc = new ycx();
    private int syc = 1;
    private String dy = "Next Ad";
    private String wie = "Next ad in %1$ds";

    public static oty ycx(String str) {
        oty otyVar = new oty();
        if (TextUtils.isEmpty(str)) {
            return otyVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            otyVar.ycx = jSONObject.optInt("auto_switch");
            otyVar.zb = jSONObject.optInt("playable_preload_count");
            otyVar.sya = jSONObject.optInt("disable_on_interaction");
            otyVar.dj = jSONObject.optInt("ceiling_type");
            otyVar.lud = jSONObject.optInt("can_loop");
            otyVar.lt = jSONObject.optInt("multi_skip_time", -1);
            otyVar.fby = jSONObject.optInt("load_more_strategy");
            otyVar.syc = jSONObject.optInt("report_show_by_percent", 1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gesture_tpl_info");
            otyVar.ul = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                xz xzVarYcx = xz.ycx(jSONObjectOptJSONObject);
                otyVar.pmi = xzVarYcx;
                if (xzVarYcx != null && !TextUtils.isEmpty(xzVarYcx.sya())) {
                    com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(new com.bytedance.sdk.openadsdk.core.ry.fby.ycx().ycx(otyVar.pmi.ycx()).zb(otyVar.pmi.zb()).sya(otyVar.pmi.sya()).dj(otyVar.pmi.dj()), "guide");
                }
                int iOptInt = otyVar.ul.optInt("delay_show_time", 5);
                otyVar.ry = iOptInt;
                if (iOptInt < 0) {
                    otyVar.ry = 5;
                }
                int iOptInt2 = otyVar.ul.optInt("dismiss_after_idle_time", 3);
                otyVar.xkz = iOptInt2;
                if (iOptInt2 <= 0) {
                    otyVar.xkz = 3;
                }
            }
            otyVar.jw = jSONObject.optString("agg_endcard_url");
            otyVar.ea = jSONObject.optBoolean("has_more");
            otyVar.ok = jSONObject.optJSONObject("session_params");
            otyVar.jc = ycx.ycx(jSONObject.optJSONObject("layout_config"));
            otyVar.uh = zb.ycx(jSONObject.optJSONObject("progress_config"));
            return otyVar;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbeSPRNFUiw==", "XfwimCmPRuk=", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            return otyVar;
        }
    }

    public int dj() {
        return this.ry;
    }

    public int dy() {
        return this.zb;
    }

    public boolean ea() {
        return this.dj == 1;
    }

    public int fby() {
        return this.fby;
    }

    public boolean jc() {
        return this.lud == 1;
    }

    public int jw() {
        return this.lt;
    }

    public ycx lt() {
        return this.jc;
    }

    public int lud() {
        return this.xkz;
    }

    public JSONObject ok() {
        return this.ok;
    }

    public boolean ry() {
        return this.ea;
    }

    public JSONObject sya() {
        xz xzVar = this.pmi;
        if (xzVar == null) {
            return null;
        }
        return xzVar.lud();
    }

    public boolean syc() {
        return this.ycx == 1;
    }

    public String ul() {
        return this.jw;
    }

    public zb wie() {
        return this.uh;
    }

    public boolean xkz() {
        return this.sya == 1;
    }

    public JSONObject zb() {
        xz xzVar = this.pmi;
        if (xzVar == null) {
            return null;
        }
        try {
            String strDj = xzVar.dj();
            if (!TextUtils.isEmpty(strDj)) {
                return new JSONObject(strDj);
            }
            String strYcx = com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx("guide", this.pmi.ycx(), this.pmi.zb());
            if (TextUtils.isEmpty(strYcx)) {
                return null;
            }
            return new JSONObject(strYcx);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbeSPRNFUiw==", "XOs5sha1bcK0T9pNgBC0LQ==", 148);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        private float dj;
        private float lud;
        private String sya;
        private int ycx;
        private String zb;

        public static zb ycx(JSONObject jSONObject) {
            zb zbVar = new zb();
            if (jSONObject == null) {
                return zbVar;
            }
            zbVar.ycx = jSONObject.optInt("progress_type", 0);
            zbVar.zb = jSONObject.optString("progress_color");
            zbVar.sya = jSONObject.optString("progress_background_color");
            zbVar.dj = jSONObject.optInt("progress_size", 0);
            zbVar.lud = jSONObject.optInt("bar_radius", 0);
            return zbVar;
        }

        public float dj() {
            return this.dj;
        }

        public float lud() {
            return this.lud;
        }

        public String sya() {
            return this.sya;
        }

        public String zb() {
            return this.zb;
        }

        public int ycx() {
            return this.ycx;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private int dj;
        private int lud;
        private int sya;
        private int ycx;
        private int zb;

        public static ycx ycx(JSONObject jSONObject) {
            ycx ycxVar = new ycx();
            if (jSONObject == null) {
                return ycxVar;
            }
            ycxVar.ycx = Math.max(0, jSONObject.optInt("padding_left", 0));
            ycxVar.zb = Math.max(0, jSONObject.optInt("padding_right", 0));
            ycxVar.sya = Math.max(0, jSONObject.optInt("padding_top", 0));
            ycxVar.dj = Math.max(0, jSONObject.optInt("padding_bottom", 0));
            ycxVar.lud = Math.max(0, jSONObject.optInt("card_spacing", 0));
            return ycxVar;
        }

        public int dj() {
            return this.zb;
        }

        public int lud() {
            return this.lud;
        }

        public int sya() {
            return this.ycx;
        }

        public int zb() {
            return this.sya;
        }

        public int ycx() {
            return this.dj;
        }
    }

    public boolean ycx() {
        return this.syc == 1;
    }
}
