package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class av {
    private int dj;
    private String dy;
    private int ea;
    private int fby;
    private boolean jc;
    private int jw;
    private String lt;
    private String lud;
    private int ok;
    private String pmi;
    private int ry;
    private boolean sya;
    private int syc;
    private int ul;
    private String wie;
    private int xkz;
    private int ycx;
    private int zb;

    public av(JSONObject jSONObject) {
        this.ok = 5;
        this.ry = 5;
        this.xkz = 10;
        this.syc = 20;
        this.dy = "Next Ad";
        this.wie = "Next ad in %1$ds";
        this.pmi = "Play Now";
        if (jSONObject == null) {
            return;
        }
        this.sya = jSONObject.optBoolean("is_playable");
        this.dj = jSONObject.optInt("playable_type", 0);
        this.lud = jSONObject.optString("playable_style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
        if (jSONObjectOptJSONObject != null) {
            this.lt = jSONObjectOptJSONObject.optString("playable_url", "");
            this.ul = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
            this.zb = jSONObjectOptJSONObject.optInt("new_style", 0);
            this.ycx = jSONObjectOptJSONObject.optInt("close_2_app", 0);
            int iYcx = ycx(this.dj);
            this.fby = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iYcx);
            this.jw = jSONObjectOptJSONObject.optInt("playable_js_timeout", iYcx);
            this.jc = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
            this.ok = jSONObjectOptJSONObject.optInt("wait_tips_time", 5);
            this.ry = jSONObjectOptJSONObject.optInt("auto_to_next_time", 5);
            this.xkz = jSONObjectOptJSONObject.optInt("next_ad_tips_show_time", 10);
            this.syc = jSONObjectOptJSONObject.optInt("max_show_time", 20);
            this.wie = jSONObjectOptJSONObject.optString("next_ad_in_xs");
            this.dy = jSONObjectOptJSONObject.optString("next_ad_text");
            this.pmi = jSONObjectOptJSONObject.optString("play_now_text");
            int iOptInt = jSONObjectOptJSONObject.optInt("countdown_show_type", 0);
            this.ea = iOptInt;
            if (iOptInt == 0 || iOptInt == 1 || iOptInt == 2) {
                return;
            }
            this.ea = 0;
        }
    }

    private static int av(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.dj;
    }

    private static av bhi(tn tnVar) {
        if (tnVar == null) {
            return null;
        }
        return tnVar.hpv();
    }

    public static boolean dj(tn tnVar) {
        return sya(tnVar) && !ul(tnVar);
    }

    public static String dv(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return null;
        }
        return avVarBhi.lt();
    }

    public static boolean dy(tn tnVar) {
        return false;
    }

    public static String ea(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return null;
        }
        return avVarBhi.lt;
    }

    public static boolean fby(tn tnVar) {
        av avVarHpv = tnVar.hpv();
        return avVarHpv != null && tnVar.qq() && avVarHpv.sya && avVarHpv.zb == 1;
    }

    public static int hf(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.sya();
    }

    public static boolean htf(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        return avVarBhi != null && avVarBhi.jc();
    }

    public static String jc(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return null;
        }
        return avVarBhi.lud;
    }

    public static int jw(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.ea;
    }

    public static boolean lt(tn tnVar) {
        return lud(tnVar) && av(tnVar) == 1;
    }

    public static boolean lud(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        return avVarBhi != null && tnVar.qq() && avVarBhi.sya && !TextUtils.isEmpty(ok(tnVar));
    }

    public static String ok(tn tnVar) {
        if (tnVar == null) {
            return null;
        }
        av avVarHpv = tnVar.hpv();
        if (avVarHpv != null && avVarHpv.sya) {
            String str = avVarHpv.lt;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (tnVar.iq() == 20) {
            return tnVar.kh();
        }
        if (tnVar.ci() != null) {
            return tnVar.ci().ok();
        }
        return null;
    }

    public static int oty(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.zb();
    }

    public static long pmi(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 5L;
        }
        return avVarBhi.fby();
    }

    public static boolean ry(tn tnVar) {
        return true;
    }

    public static boolean sya(tn tnVar) {
        return zb(tnVar) && av(tnVar) == 1;
    }

    public static int syc(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.ul;
    }

    public static int thx(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.ycx();
    }

    public static String tn(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return null;
        }
        return avVarBhi.ul();
    }

    public static int tru(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 0;
        }
        return avVarBhi.dj();
    }

    public static long uh(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return 5L;
        }
        return avVarBhi.jw();
    }

    public static boolean ul(tn tnVar) {
        av avVarHpv = tnVar.hpv();
        return avVarHpv != null && avVarHpv.sya && avVarHpv.zb == 1;
    }

    public static long wie(tn tnVar) {
        return Math.max(pmi(tnVar), uh(tnVar));
    }

    public static String wwx(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        if (avVarBhi == null) {
            return null;
        }
        return avVarBhi.lud();
    }

    public static boolean xkz(tn tnVar) {
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
        return zbVarCi != null && zbVarCi.htf() == 1;
    }

    public static int ycx(tn tnVar) {
        int i2;
        av avVarHpv = tnVar.hpv();
        if (avVarHpv != null && (i2 = avVarHpv.ycx) >= 0 && i2 <= 100) {
            return i2;
        }
        return 0;
    }

    public static boolean zb(tn tnVar) {
        av avVarBhi = bhi(tnVar);
        return (avVarBhi == null || !avVarBhi.sya || TextUtils.isEmpty(ok(tnVar))) ? false : true;
    }

    public boolean jc() {
        return this.jc;
    }

    public int jw() {
        return this.jw;
    }

    public int dj() {
        return this.syc;
    }

    public String lt() {
        return this.wie;
    }

    public int sya() {
        return this.xkz;
    }

    public String ul() {
        return this.pmi;
    }

    public int ycx() {
        return this.ok;
    }

    private static int ycx(int i2) {
        return i2 == 1 ? 10 : 5;
    }

    public int fby() {
        return this.fby;
    }

    public int zb() {
        return this.ry;
    }

    public String lud() {
        return this.dy;
    }
}
