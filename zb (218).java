package com.bykv.vk.openvk.ycx.ycx.ycx.sya;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private double dj;
    private double ea;
    private String fby;
    private String jc;
    private String jw;
    private String lt;
    private String lud;
    private int ok;
    private int ry;
    private long sya;
    private String ul;
    private int ycx;
    private int zb;
    private float xkz = -1.0f;
    private int syc = 0;
    private int dy = 0;
    private int wie = 0;
    private int pmi = 0;
    private int uh = 307200;
    private int htf = 1;

    public int dj() {
        return this.ry;
    }

    public int dy() {
        return this.wie;
    }

    public String ea() {
        return this.ul;
    }

    public float fby() {
        return this.xkz;
    }

    public int htf() {
        return this.dy;
    }

    public void jc(int i2) {
        this.htf = Math.min(4, Math.max(1, i2));
    }

    public String jw() {
        return this.lud;
    }

    public double lt() {
        return this.dj;
    }

    public long lud() {
        return this.sya;
    }

    public String ok() {
        return this.fby;
    }

    public JSONObject pmi() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", zb());
            jSONObject.put("cover_url", jc());
            jSONObject.put("cover_width", sya());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, ok());
            jSONObject.put("file_hash", xkz());
            jSONObject.put("resolution", jw());
            jSONObject.put(TJAdUnitConstants.String.SIZE, lud());
            jSONObject.put("video_duration", lt());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, ea());
            jSONObject.put("playable_download_url", ry());
            jSONObject.put("if_playable_loading_show", uh());
            jSONObject.put("remove_loading_page_type", htf());
            jSONObject.put("fallback_endcard_judge", ycx());
            jSONObject.put("video_preload_size", syc());
            jSONObject.put("reward_video_cached_type", dy());
            jSONObject.put("execute_cached_type", wie());
            jSONObject.put("endcard_render", dj());
            jSONObject.put("replay_time", wwx());
            jSONObject.put("play_speed_ratio", fby());
            if (ul() <= 0.0d) {
                return jSONObject;
            }
            jSONObject.put("start", ul());
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Unyo9O0lE=", "becpkAyVZ8GP", "T+EHhgyyRsWK", 256);
            return jSONObject;
        }
    }

    public String ry() {
        return this.jw;
    }

    public int sya() {
        return this.zb;
    }

    public int syc() {
        if (this.uh < 0) {
            this.uh = 307200;
        }
        long j = this.uh;
        long j2 = this.sya;
        if (j > j2) {
            this.uh = (int) j2;
        }
        return this.uh;
    }

    public boolean thx() {
        return this.wie == 0;
    }

    public int uh() {
        return this.syc;
    }

    public double ul() {
        return this.ea;
    }

    public int wie() {
        return this.pmi;
    }

    public int wwx() {
        return this.htf;
    }

    public String xkz() {
        if (TextUtils.isEmpty(this.jc)) {
            this.jc = com.bykv.vk.openvk.ycx.ycx.ycx.ul.zb.ycx(this.ul);
        }
        return this.jc;
    }

    public int ycx() {
        return this.ok;
    }

    public int zb() {
        return this.ycx;
    }

    public void dj(int i2) {
        this.ry = i2;
    }

    public void fby(int i2) {
        this.syc = i2;
    }

    public void jw(int i2) {
        this.dy = i2;
    }

    public void lt(String str) {
        this.jc = str;
    }

    public void lud(String str) {
        this.jw = str;
    }

    public void sya(int i2) {
        this.zb = i2;
    }

    public void ul(int i2) {
        this.pmi = i2;
    }

    public void ycx(int i2) {
        this.ok = i2;
    }

    public void zb(int i2) {
        this.ycx = i2;
    }

    public void dj(String str) {
        this.fby = str;
    }

    public void lt(int i2) {
        this.wie = i2;
    }

    public void lud(int i2) {
        this.uh = i2;
    }

    public void sya(String str) {
        this.ul = str;
    }

    public void ycx(long j) {
        this.sya = j;
    }

    public void zb(String str) {
        this.lt = str;
    }

    public void ycx(double d) {
        this.dj = d;
    }

    public void ycx(String str) {
        this.lud = str;
    }

    public String jc() {
        return this.lt;
    }
}
