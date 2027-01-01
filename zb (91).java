package com.bytedance.sdk.openadsdk.core.settings;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public int aeu;
    public boolean av;
    public boolean bhi;
    public int dj;
    public int dv;
    public int dy;
    public int ea;
    public int fby;
    public int hf;
    public int htf;
    public int jc;
    public int jw;
    public int lt;
    public int lud;
    public int ok;
    public int oty;
    public int pmi;
    public boolean rmf;
    public int ry;
    public int sya;
    public int syc;
    public boolean thx;
    public List<String> tn;
    public int tru;
    public int uh;
    public int ul;
    public int wie;
    public int wwx;
    public int xkz;
    public JSONObject xz;
    public String ycx;
    public int zb;

    public zb(JSONObject jSONObject) {
        this.zb = 1;
        this.sya = 1;
        this.dj = 2;
        this.lud = 1;
        this.lt = 100;
        this.ul = 0;
        this.fby = 2;
        this.jw = 1;
        this.jc = 3;
        this.ea = 30;
        this.ok = 30;
        this.ry = 1;
        this.xkz = 1;
        this.syc = 2;
        this.dy = 5000;
        this.wie = 2;
        this.pmi = 3500;
        this.uh = 0;
        this.htf = 5;
        this.thx = false;
        this.wwx = 0;
        this.dv = 2;
        this.oty = 0;
        this.hf = 0;
        this.tru = 5;
        this.bhi = true;
        this.av = false;
        this.rmf = false;
        this.aeu = -1;
        new JSONObject();
        this.xz = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.ycx = jSONObject.optString("code_id");
        this.zb = jSONObject.optInt("auto_play", 1);
        this.aeu = jSONObject.optInt("endcard_close_time", -1);
        this.sya = jSONObject.optInt("voice_control", 1);
        this.dj = jSONObject.optInt("rv_preload", 2);
        this.lud = jSONObject.optInt("nv_preload", 1);
        this.lt = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.ul = jSONObject.optInt("skip_time_displayed", 0);
        this.fby = jSONObject.optInt("video_skip_result", 2);
        this.jw = jSONObject.optInt("reg_creative_control", 1);
        this.jc = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt = jSONObject.optInt("rv_skip_time", 30);
        this.ea = iOptInt;
        if (iOptInt < 0) {
            this.ea = 30;
        }
        this.ry = jSONObject.optInt("voice_control", 1);
        this.xkz = jSONObject.optInt("if_show_win", 1);
        this.syc = jSONObject.optInt("sp_preload", 2);
        this.dy = jSONObject.optInt("stop_time", 5000);
        this.wie = jSONObject.optInt("native_playable_delay", 2);
        this.pmi = jSONObject.optInt("time_out_control", -1);
        this.uh = jSONObject.optInt("playable_reward_type", 0);
        this.wwx = jSONObject.optInt("reward_is_callback", 0);
        int iOptInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.htf = iOptInt2;
        if (iOptInt2 < 0) {
            this.htf = 5;
        }
        ycx(jSONObject.optJSONArray("parent_tpl_ids"));
        this.dv = jSONObject.optInt("slot_type", 2);
        this.thx = jSONObject.optBoolean("close_on_click", false);
        this.oty = jSONObject.optInt("allow_system_back", 0);
        this.hf = jSONObject.optInt("splash_skip_time", 0);
        this.tru = jSONObject.optInt("splash_image_count_down_time", 5);
        this.av = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.rmf = jSONObject.optBoolean("splash_close_on_click", false);
        this.bhi = jSONObject.optBoolean("allow_mediaview_click", true);
        if (!ycx(this.sya)) {
            this.sya = 1;
        }
        if (!ycx(this.ry)) {
            this.ry = 1;
        }
        this.ok = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    public void ycx(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.tn = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                this.tn.add(jSONArray.get(i2).toString());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXtJP", "SOs5pQKubMmUfsdRpRWz", 176);
                return;
            }
        }
    }

    private static boolean ycx(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public zb(String str, int i2) {
        this.zb = 1;
        this.sya = 1;
        this.dj = 2;
        this.lud = 1;
        this.lt = 100;
        this.ul = 0;
        this.fby = 2;
        this.jw = 1;
        this.jc = 3;
        this.ea = 30;
        this.ok = 30;
        this.ry = 1;
        this.xkz = 1;
        this.syc = 2;
        this.dy = 5000;
        this.wie = 2;
        this.pmi = 3500;
        this.uh = 0;
        this.htf = 5;
        this.thx = false;
        this.wwx = 0;
        this.dv = 2;
        this.oty = 0;
        this.hf = 0;
        this.tru = 5;
        this.bhi = true;
        this.av = false;
        this.rmf = false;
        this.aeu = -1;
        this.xz = new JSONObject();
        this.ycx = str;
        this.sya = i2;
    }
}
