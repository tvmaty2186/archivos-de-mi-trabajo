package com.bytedance.sdk.openadsdk.dj;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class uh implements com.bytedance.sdk.openadsdk.dj.dj.lud {
    private Boolean dj;
    private JSONArray fby;
    private JSONObject lt;
    private AtomicBoolean lud;
    private Boolean sya;
    private JSONArray ul;
    private String ycx;
    private tn zb;

    public uh(int i2, String str, tn tnVar) {
        this.ycx = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.sya = bool;
        this.dj = bool;
        this.lud = new AtomicBoolean(false);
        this.ycx = str;
        this.zb = tnVar;
        this.lt = new JSONObject();
        this.ul = new JSONArray();
        this.fby = new JSONArray();
        ycx(this.lt, "webview_source", Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dy() {
        return this.dj.booleanValue() || this.sya.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "S/s5vA26ZvOPYMRSgj6iIl7tOQ==", 425);
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void dj() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.28
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lud
    public void ea() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.10
            @Override // java.lang.Runnable
            public void run() {
                if (uh.this.dy()) {
                    if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(uh.this.zb) && uh.this.lud.get()) {
                        return;
                    }
                    if (uh.this.ul != null && uh.this.ul.length() != 0) {
                        try {
                            uh.this.lt.put("native_switchBackgroundAndForeground", uh.this.ul);
                        } catch (Exception e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIx+/dQ==", "Sfsj", 379);
                        }
                    }
                    if (uh.this.fby != null && uh.this.fby.length() != 0) {
                        try {
                            uh.this.lt.put("intercept_source", uh.this.fby);
                        } catch (Exception e2) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIx+/dQ==", "Sfsj", 385);
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", uh.this.lt);
                    } catch (JSONException e3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIx+/dQ==", "Sfsj", 391);
                        htf.ycx("WebviewTimeTrack", "trySendTrackInfo json error", e3);
                    }
                    if (com.bytedance.sdk.openadsdk.core.jc.zb().wie() && uh.this.lt != null) {
                        JSONObject unused = uh.this.lt;
                    }
                    uh.this.lud.set(true);
                    sya.zb(uh.this.zb, uh.this.ycx, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.sya
    public void fby() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.3
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "type", "native_enterBackground");
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.ul, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lud
    public void jc() {
        this.sya = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.sya
    public void jw() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.4
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "type", "native_enterForeground");
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.ul, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void lt(final String str) {
        try {
            com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "VOAYsgayW8KOTtJPvwSjK179Pg==", 592);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void lud(final String str) {
        try {
            com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.20
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "VOAYsgayW8KOTtJPqQelJk8=", 575);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.zb
    public void ok() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.14
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                uh.this.ycx(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis2));
                uh uhVar2 = uh.this;
                uhVar2.ycx(uhVar2.lt, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.zb
    public void ry() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.15
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void sya(final int i2, final String str) {
        try {
            com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.22
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    uh.this.ycx(jSONObject, "code", Integer.valueOf(i2));
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "VOAYsgayW8KOTtJPqQOyJ0k=", EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.dj
    public void syc() {
        try {
            com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.17
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "VOAfkA24bNWkQ9N7hR+pO1M=", 527);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.sya
    public void ul() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.dj
    public void xkz() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.16
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void zb(final String str, final long j, final long j2, final int i2) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, "start_ts", Long.valueOf(j));
                uh.this.ycx(jSONObject, "end_ts", Long.valueOf(j2));
                uh.this.ycx(jSONObject, "intercept_type", Integer.valueOf(i2));
                uh.this.ycx(jSONObject, "type", "intercept_js");
                uh.this.ycx(jSONObject, "url", str);
                uh.this.ycx(jSONObject, "duration", Long.valueOf(j2 - j));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.fby, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void dj(final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.18
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void ul(final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.24
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.dj
    public void zb() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.12
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void zb(final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "jsb", str);
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void zb(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (uh.this.lt == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, next, jSONObject.opt(next));
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void zb(final int i2, final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.13
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "code", Integer.valueOf(i2));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.sya
    public void lt() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.31
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void lud() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.29
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.sya
    public void sya() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.27
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void sya(final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.11
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.dj
    public void ycx() {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh uhVar = uh.this;
                uhVar.ycx(jSONObject, "render_sequence", Integer.valueOf(uhVar.zb.tx()));
                if (uh.this.zb != null) {
                    tn.ycx ycxVarJp = uh.this.zb.jp();
                    uh uhVar2 = uh.this;
                    if (ycxVarJp != null) {
                        boolean zOk = uhVar2.zb.jp().ok();
                        uh uhVar3 = uh.this;
                        if (zOk) {
                            uhVar3.ycx(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj()));
                            uh.this.ycx(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj()));
                        } else {
                            uhVar3.ycx(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().sya()));
                            uh.this.ycx(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().sya()));
                        }
                    } else if (uhVar2.zb.nc() != null) {
                        uh.this.ycx(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj()));
                        uh.this.ycx(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj()));
                    }
                }
                uh uhVar4 = uh.this;
                uhVar4.ycx(uhVar4.lt, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.dj
    public void ycx(final int i2, final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.23
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "code", Integer.valueOf(i2));
                String str2 = str;
                if (str2 != null) {
                    uh.this.ycx(jSONObject, "reason", str2);
                }
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.zb
    public void ycx(final int i2) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.26
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "backup_type", Integer.valueOf(i2));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void ycx(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.30
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                uh.this.ycx(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void ycx(final String str, final long j, final long j2, final int i2) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j2 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, "start_ts", Long.valueOf(j));
                uh.this.ycx(jSONObject, "end_ts", Long.valueOf(j2));
                uh.this.ycx(jSONObject, "intercept_type", Integer.valueOf(i2));
                uh.this.ycx(jSONObject, "type", "intercept_html");
                uh.this.ycx(jSONObject, "url", str);
                uh.this.ycx(jSONObject, "duration", Long.valueOf(j2 - j));
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.fby, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void ycx(final String str) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "jsb", str);
                uh uhVar = uh.this;
                uhVar.ycx(uhVar.lt, "webview_jsb_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lud
    public void ycx(boolean z) {
        this.dj = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject, String str, Object obj) {
        ycx(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "S/s5vA26ZvOPYMRSgjCyOlr3", 442);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.ycx
    public void ycx(final String str, final boolean z) {
        try {
            com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.19
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    uh.this.ycx(jSONObject, "isReuse", Integer.valueOf(z ? 1 : 0));
                    uh uhVar = uh.this;
                    uhVar.ycx(uhVar.lt, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "bOsvgwq5fvOJR9JpnhCjIw==", "VOAYsgayW8KOTtJPvwWhOk8=", 558);
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.dj.dj.lt
    public void ycx(final int i2, final int i3) {
        com.bytedance.sdk.component.utils.jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dj.uh.25
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uh.this.ycx(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                uh.this.ycx(jSONObject, "isWebViewCache", Integer.valueOf(i2));
                if (uh.this.zb != null) {
                    boolean zAg = uh.this.zb.ag();
                    uh uhVar = uh.this;
                    if (zAg) {
                        uhVar.ycx(jSONObject, "engine_version", "v3");
                    } else {
                        uhVar.ycx(jSONObject, "engine_version", "v1");
                    }
                }
                uh.this.ycx(jSONObject, "webview_reuse_count", Integer.valueOf(i3));
                uh uhVar2 = uh.this;
                uhVar2.ycx(uhVar2.lt, "before_webview_request", jSONObject);
            }
        });
    }

    public uh() {
        this.ycx = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.sya = bool;
        this.dj = bool;
        this.lud = new AtomicBoolean(false);
    }
}
