package com.bytedance.sdk.openadsdk.core.xkz;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private long dy;
    private boolean htf;
    private boolean pmi;
    private boolean syc;
    private String thx;
    private boolean uh;
    private tn wie;
    private String wwx;
    private final AtomicBoolean ry = new AtomicBoolean(false);
    private final AtomicBoolean xkz = new AtomicBoolean(false);
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> zb = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> sya = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> dj = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> lud = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> lt = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ul = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> fby = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> jw = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> jc = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.zb> ea = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.ycx> ok = new ArrayList();

    public void dj(long j) {
        if (!ycx(j, this.lud, null, new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(this.syc ? "video_progress" : CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, this.wie, 1.0f)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_complete", (JSONObject) null);
    }

    public void ea(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.jw.addAll(list);
    }

    public void fby(long j) {
        if (!ycx(j, this.jw, null, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_MUTE, this.wie, j)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_mute", (JSONObject) null);
    }

    public void jc(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.ycx.addAll(list);
    }

    public void jw(long j) {
        if (!ycx(j, this.jc, null, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, this.wie, j)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_unmute", (JSONObject) null);
    }

    public void lt(long j) {
        if (!ycx(j, this.ul, null, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("skip", this.wie)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_skip", (JSONObject) null);
    }

    public void lud(long j) {
        if (this.xkz.compareAndSet(false, true)) {
            ycx(j, this.lt, (com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx) null);
        }
    }

    public void ok(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.jc.addAll(list);
    }

    public void sya(long j) {
        if (!ycx(j, this.dj, null, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_RESUME, this.wie, j)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_resume", (JSONObject) null);
    }

    public void ul(long j) {
        if (!ycx(j, this.fby, null, new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(this.syc ? "click" : "clickTracking", this.wie)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_video_click", (JSONObject) null);
    }

    public void ycx(long j, long j2, lt ltVar) {
        com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb zbVar;
        if (System.currentTimeMillis() - this.dy >= 1000 && j >= 0 && j2 > 0) {
            this.dy = System.currentTimeMillis();
            float f = j / j2;
            List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> listYcx = ycx(j, f);
            float f2 = 0.25f;
            if (f < 0.25f || this.pmi) {
                f2 = 0.5f;
                if (f < 0.5f || this.uh) {
                    f2 = 0.75f;
                    if (f < 0.75f || this.htf) {
                        zbVar = null;
                    } else {
                        ycx("thirdQuartile");
                        this.htf = true;
                        if (ltVar != null) {
                            ycx(ltVar, 8);
                        }
                        if (!this.syc) {
                            zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("thirdQuartile", this.wie, 0.75f);
                            f = f2;
                        }
                        f = f2;
                        zbVar = null;
                    }
                } else {
                    ycx(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                    this.uh = true;
                    if (ltVar != null) {
                        ycx(ltVar, 7);
                    }
                    if (!this.syc) {
                        zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, this.wie, 0.5f);
                        f = f2;
                    }
                    f = f2;
                    zbVar = null;
                }
            } else {
                ycx("firstQuartile");
                this.pmi = true;
                if (ltVar != null) {
                    ycx(ltVar, 6);
                }
                if (!this.syc) {
                    zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("firstQuartile", this.wie, 0.25f);
                    f = f2;
                }
                f = f2;
                zbVar = null;
            }
            if (f < 0.03f) {
                f = 0.0f;
            }
            if (!this.syc && !listYcx.isEmpty()) {
                com.bytedance.sdk.openadsdk.core.xkz.zb.sya syaVar = listYcx.get(0);
                if ((syaVar instanceof com.bytedance.sdk.openadsdk.core.xkz.zb.ycx) && ((com.bytedance.sdk.openadsdk.core.xkz.zb.ycx) syaVar).ycx() == 0) {
                    com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_start", (JSONObject) null);
                    zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("start", this.wie, f);
                }
            }
            if (listYcx.isEmpty()) {
                return;
            }
            if (zbVar == null) {
                zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("video_progress", this.wie, f);
            }
            ycx(j, listYcx, null, zbVar);
        }
    }

    public void zb(long j) {
        if (!ycx(j, this.sya, null, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, this.wie, j)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_pause", (JSONObject) null);
    }

    public void lud(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.lt.addAll(list);
    }

    public void lt(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.ul.addAll(list);
    }

    public void ul(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.fby.addAll(list);
    }

    public void fby(List<com.bytedance.sdk.openadsdk.core.xkz.zb.zb> list) {
        this.ea.addAll(list);
        Collections.sort(this.ea);
    }

    public void jw(List<com.bytedance.sdk.openadsdk.core.xkz.zb.ycx> list) {
        this.ok.addAll(list);
        Collections.sort(this.ok);
    }

    public void sya(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.dj.addAll(list);
    }

    public void zb(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.sya.addAll(list);
    }

    public void dj(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.lud.addAll(list);
    }

    public void ycx(long j) {
        if (this.ry.compareAndSet(false, true)) {
            if (!ycx(j, this.zb, null, new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(this.syc ? "show_impression" : "impression", this.wie)) || this.syc) {
                return;
            }
            com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_impression", (JSONObject) null);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar) {
        if (!ycx(-1L, this.ycx, ycxVar, this.syc ? null : new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("error", this.wie, 0.0f)) || this.syc) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_error", (JSONObject) null);
    }

    public void ycx(int i2, long j, long j2) {
        if (System.currentTimeMillis() - this.dy < 1000) {
            return;
        }
        this.dy = System.currentTimeMillis();
        float f = j / j2;
        List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> listYcx = ycx(j, f);
        com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb zbVar = null;
        if (i2 != 6) {
            if (i2 == 7) {
                ycx(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                this.uh = true;
                f = 0.5f;
                if (!this.syc) {
                    zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, this.wie, 0.5f);
                }
            } else if (i2 != 8) {
                if (i2 == 15 && (listYcx.get(0) instanceof com.bytedance.sdk.openadsdk.core.xkz.zb.ycx)) {
                    com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_start", (JSONObject) null);
                    zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("start", this.wie, f);
                }
            } else {
                ycx("thirdQuartile");
                this.htf = true;
                f = 0.75f;
                if (!this.syc) {
                    zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("thirdQuartile", this.wie, 0.75f);
                }
            }
        } else if (!this.pmi) {
            ycx("firstQuartile");
            this.pmi = true;
            f = 0.25f;
            if (!this.syc) {
                zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("firstQuartile", this.wie, 0.25f);
            }
        }
        if (listYcx.isEmpty()) {
            return;
        }
        if (zbVar == null) {
            zbVar = new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb("video_progress", this.wie, f);
        }
        ycx(j, listYcx, null, zbVar);
    }

    private void ycx(final lt ltVar, final int i2) {
        com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xkz.dj.1
            @Override // java.lang.Runnable
            public void run() {
                lt ltVar2 = ltVar;
                if (ltVar2 != null) {
                    ltVar2.ycx(i2);
                }
            }
        });
    }

    private void ycx(String str) {
        try {
            if (this.syc) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
                com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "vast_play_track", jSONObject);
            } else if ("firstQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_first_quartile", (JSONObject) null);
            } else if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equals(str)) {
                com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_midpoint", (JSONObject) null);
            } else if ("thirdQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.dj.sya.zb(this.wie, this.thx, "track_third_quartile", (JSONObject) null);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGFw==", "becpkAyIe8aDQdJPnw==", "Ses9mhGoT9WBScNUgx+hJA==", 323);
        }
    }

    private boolean ycx(long j, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list, com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar, com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb zbVar) {
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi;
        tn tnVar = this.wie;
        String strEa = null;
        if (tnVar != null && (zbVarCi = tnVar.ci()) != null) {
            strEa = zbVarCi.ea();
        }
        return com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(this.wie, list, ycxVar, j, strEa, zbVar, ycx());
    }

    private String ycx() {
        if (this.wwx == null) {
            this.wwx = UUID.randomUUID().toString();
        }
        return this.wwx;
    }

    private boolean ycx(long j, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list, com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar) {
        return ycx(j, list, ycxVar, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx(long j, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.ea.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.xkz.zb.zb zbVar = this.ea.get(i2);
            if (zbVar.ycx(f)) {
                arrayList.add(zbVar);
            }
        }
        for (int i3 = 0; i3 < this.ok.size(); i3++) {
            com.bytedance.sdk.openadsdk.core.xkz.zb.ycx ycxVar = this.ok.get(i3);
            if (ycxVar.ycx(j)) {
                arrayList.add(ycxVar);
            }
        }
        return arrayList;
    }

    public void ycx(List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) {
        this.zb.addAll(list);
    }

    public void ycx(JSONObject jSONObject) {
        jc(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("errorTrackers")));
        ycx(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("impressionTrackers")));
        zb(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("pauseTrackers"), true));
        sya(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("resumeTrackers"), true));
        dj(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("completeTrackers")));
        lud(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("closeTrackers")));
        lt(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("skipTrackers")));
        ul(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("clickTrackers")));
        ea(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("muteTrackers"), true));
        ok(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(jSONObject.optJSONArray("unMuteTrackers"), true));
        fby(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb(jSONObject.optJSONArray("fractionalTrackers")));
        jw(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.sya(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void ycx(tn tnVar) {
        this.wie = tnVar;
        this.thx = tnVar.lud();
        this.syc = tnVar.wnd();
    }

    public void ycx(String str, long j) {
        if (TextUtils.isEmpty(str) || j < 0) {
            return;
        }
        jw(Collections.singletonList(new com.bytedance.sdk.openadsdk.core.xkz.zb.ycx.C0126ycx(str, j).ycx()));
    }

    public void ycx(String str, float f) {
        if (TextUtils.isEmpty(str) || f < 0.0f) {
            return;
        }
        fby(Collections.singletonList(new com.bytedance.sdk.openadsdk.core.xkz.zb.zb.ycx(str, f).ycx()));
    }

    public void ycx(dj djVar) {
        jc(djVar.ycx);
        ycx(djVar.zb);
        zb(djVar.sya);
        sya(djVar.dj);
        dj(djVar.lud);
        lud(djVar.lt);
        lt(djVar.ul);
        ul(djVar.fby);
        ea(djVar.jw);
        ok(djVar.jc);
        fby(djVar.ea);
        jw(djVar.ok);
    }
}
