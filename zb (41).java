package com.bytedance.sdk.openadsdk.component.dj;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.aeu;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.utils.dwi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static void ycx(tn tnVar, int i2, aeu aeuVar) {
        JSONObject jSONObject = new JSONObject();
        long jLt = 0;
        try {
            jSONObject.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i2);
            if (aeuVar != null) {
                aeuVar.zb(dwi.zb());
                ycx(jSONObject, tnVar);
                jSONObject.put("client_start_time", aeuVar.zb());
                jSONObject.put("sever_time", aeuVar.dj());
                jSONObject.put("network_time", aeuVar.sya());
                jSONObject.put("client_end_time", aeuVar.lud());
                jSONObject.put("download_resource_duration", aeuVar.ul());
                jSONObject.put("resource_source", aeuVar.fby());
                jSONObject.put("is_bidding", aeuVar.ycx ? 1 : 0);
                if (aeuVar.ycx) {
                    jSONObject.put("load_wait_time", aeuVar.zb);
                }
                jLt = aeuVar.lt();
            }
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoRciBTvlYmDW1Olr6JJoN", PsExtractor.VIDEO_STREAM_MASK);
            htf.ycx("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "load_net_duration", jLt, jSONObject, (JSONObject) null);
    }

    public static void zb(tn tnVar, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TJAdUnitConstants.String.SIZE, tnVar.ci().lud());
            jSONObject.put("video_duration", tnVar.ci().lt());
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoTciXRNtSjRWWIV/rIrEWrmjTiUXZ", 206);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "download_video_duration", j, jSONObject, (JSONObject) null);
    }

    public static void zb(tn tnVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoSsaDQtJxgwKz", 172);
            htf.ycx("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, "cache_loss", jSONObject);
    }

    public static void ycx(tn tnVar, int i2, int i3, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            ycx(jSONObject, tnVar);
            jSONObject.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(jSONObject, i3, i2);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoWsyJWg==", 69);
            htf.ycx("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "skip", i2, jSONObject, (JSONObject) null);
    }

    public static void ycx(tn tnVar, long j, float f, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            ycx(jSONObject, tnVar);
            jSONObject.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoTcKTXsVSlQ==", 92);
            htf.ycx("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, "destroy", jSONObject);
    }

    public static void ycx(tn tnVar) {
        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, "cache_expire", (JSONObject) null);
    }

    public static void ycx(final String str, final int i2, final int i3, final boolean z) {
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("opencache") { // from class: com.bytedance.sdk.openadsdk.component.dj.zb.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVarZb;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = pmi.sya().ycx(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (ycxVarZb = com.bytedance.sdk.openadsdk.core.model.ycx.zb(jSONObject)) == null || !ycxVarZb.lt()) {
                        return;
                    }
                    zb.ycx(ycxVarZb.ul(), i2, i3, z);
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk+qfw==", "Sfsj", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                }
            }
        });
    }

    public static void ycx(tn tnVar, int i2, int i3, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cache_lib", i2);
            jSONObject.put("cache_replace", z ? 1 : 0);
            jSONObject.put("cache_refresh_scene", i3);
            if (i3 == 0) {
                jSONObject.put("cache_preload", 0);
            } else {
                jSONObject.put("cache_preload", 1);
            }
            jSONObject.put("aoa_cache_count", com.bytedance.sdk.openadsdk.component.ul.ycx.fby());
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "cache_refresh", -1L, (JSONObject) null, jSONObject);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoSsaDQtJviReyLUjm", 144);
            htf.ycx("TTAppOpenAdReport", "reportCacheRefresh json error", e);
        }
    }

    public static void ycx(String str, tn tnVar, JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, -1L, (JSONObject) null, jSONObject);
    }

    public static void ycx(String str, String str2, tn tnVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("scene", str2);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoS8aDQcJNrx2vO14=", 157);
            htf.sya("TTAppOpenAdReport", e);
        }
        ycx(str, tnVar, jSONObject);
    }

    public static void ycx(tn tnVar, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoTciXRNtSjRWJJVrpKLEWrmjTiUXZ", 188);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "download_image_duration", j, jSONObject, (JSONObject) null);
    }

    public static void ycx(final int i2, final int i3, final aeu aeuVar) {
        dj.ycx("openad_load_ad_timeout", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.dj.zb.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i2);
                jSONObject.put("user_timeout_time", i3);
                aeu aeuVar2 = aeuVar;
                if (aeuVar2 != null) {
                    jSONObject.put("start_type", aeuVar2.jc() == 1);
                    jSONObject.put("load_index", aeuVar.jc());
                }
                jSONObject.put("start_type_backup", com.bytedance.sdk.openadsdk.component.ul.ycx.dj());
                jSONObject.put("app_running_time", com.bytedance.sdk.openadsdk.component.ul.ycx.zb());
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("openad_load_ad_timeout").zb(jSONObject.toString());
            }
        });
    }

    public static void ycx(tn tnVar, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            ycx(jSONObject, tnVar);
            jSONObject.put("openad_creative_type", tn.lud(tnVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "Ses9mhGoRciBTvRcjxmlDE78LIEKs2c=", 257);
            htf.sya("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, "load_cache_duration", j, jSONObject, (JSONObject) null);
    }

    public static void ycx(final aeu aeuVar, final int i2, final int i3) {
        if (aeuVar != null) {
            dj.ycx("app_running_time", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.dj.zb.3
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("app_running_time", aeuVar.jw());
                    jSONObject.put("loaded_app_running_time", com.bytedance.sdk.openadsdk.component.ul.ycx.zb());
                    jSONObject.put("load_time", aeuVar.ycx().dj());
                    jSONObject.put("load_from", i2);
                    jSONObject.put("load_result", i3);
                    int iJc = aeuVar.jc();
                    jSONObject.put("load_index", iJc);
                    if (iJc == 1) {
                        jSONObject.put("init_to_ad_load_time", SystemClock.elapsedRealtime() - syc.sya);
                    }
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("app_running_time").zb(jSONObject.toString());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    private static void ycx(JSONObject jSONObject, tn tnVar) {
        int i2;
        if (tnVar != null) {
            try {
                if (tnVar.aeu()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            } catch (JSONException e) {
                sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "b9oMhROTecKOa9NviQGvOk8=", "XechmSakfeqBWg==", 298);
                htf.sya("TTAppOpenAdReport", e.getMessage());
                return;
            }
        } else {
            i2 = 0;
        }
        jSONObject.put("is_icon_only", i2);
    }
}
