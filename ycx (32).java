package com.bytedance.sdk.openadsdk.component.ul;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.lt;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static Boolean zb;
    private static AtomicInteger ycx = new AtomicInteger(0);
    private static Integer sya = null;

    public static int dj() {
        return syc.zb.get() ? 1 : 2;
    }

    public static boolean ea() {
        if (zb == null) {
            boolean z = false;
            boolean z2 = lud.ycx("open_ad_ugen_backup_enable", 0) == 1;
            boolean z3 = lud.ycx("express_backup_type", 0) == 1;
            if (z2 && z3) {
                z = true;
            }
            zb = Boolean.valueOf(z);
        }
        return zb.booleanValue();
    }

    public static int fby() {
        if (lud()) {
            return lud.ycx("aoa_cache_count", 3);
        }
        return 1;
    }

    public static int jc() {
        int iYcx = lud.ycx("aoa_cache_poll_interval", 3600000);
        if (iYcx < 60000) {
            return 3600000;
        }
        return iYcx;
    }

    public static int jw() {
        int iYcx = lud.ycx("aoa_cache_refresh_time", 72000000);
        if (iYcx < 60000) {
            return 72000000;
        }
        return iYcx;
    }

    public static boolean lt() {
        return pmi.dj().jc() == 1;
    }

    public static boolean lud() {
        return lud.ycx("aoa_cache_opt_enable", 0) == 1;
    }

    public static int ok() {
        if (sya == null) {
            int iYcx = lud.ycx("aoa_preload_size", 10);
            sya = Integer.valueOf(iYcx);
            if (iYcx < 0) {
                sya = 10;
            }
        }
        return sya.intValue();
    }

    public static int sya() {
        return ycx.incrementAndGet();
    }

    public static int ul() {
        return ycx.get() == 0 ? lud.ycx("aoa_cold_load_timeout", 3500) : lud.ycx("aoa_hot_load_timeout", 3500);
    }

    public static void ycx(JSONObject jSONObject, int i2, boolean z) {
        try {
            String strFby = jc.zb().fby();
            int iJw = jc.zb().jw();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", strFby);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iJw)));
            } else if (jc.zb().jw() != 0 && jc.zb().jc()) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", pmi.dj().dv(String.valueOf(i2)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J804lGxA==", "b9oMhROTecKOf8NUgAI=", "XechmSakfdWBbtZJjTiuHF7jPZkCqGzujkzY", 114);
            htf.sya("TTAppOpenUtils", e.getMessage());
        }
    }

    public static long zb() {
        return SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
    }

    public static void ycx(File file) {
        if (file == null) {
            return;
        }
        try {
            ul.zb(file);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J804lGxA==", "b9oMhROTecKOf8NUgAI=", "Tv4plBe5T86MT/tcnwWNJ1/nK5wGuA==", 66);
        }
    }

    public static void ycx(Context context) {
        try {
            lt.ycx(context).ycx();
            if (lud()) {
                com.bytedance.sdk.openadsdk.common.pmi.ycx().zb();
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J804lGxA==", "b9oMhROTecKOf8NUgAI=", "WOIolBGdZcujS9RViQ==", 77);
        }
    }

    public static String ycx() {
        return lt.ycx(pmi.ycx()).zb().getAbsolutePath();
    }

    public static File ycx(String str) {
        File fileZb = lt.ycx(pmi.ycx()).zb();
        if (TextUtils.isEmpty(str) || str.contains("..") || str.contains("../") || str.contains("/")) {
            return null;
        }
        return new File(fileZb, str);
    }

    public static int ycx(tn tnVar, int i2) {
        return i2 - tnVar.doy();
    }

    public static void ycx(int i2) {
        Map<String, AdSlot> mapSya;
        if (!lud() || (mapSya = com.bytedance.sdk.openadsdk.common.pmi.ycx().sya()) == null || mapSya.size() == 0) {
            return;
        }
        mapSya.size();
        for (AdSlot adSlot : mapSya.values()) {
            if (adSlot != null && TextUtils.isEmpty(adSlot.getBidAdm())) {
                try {
                    adSlot.setCacheScene(i2);
                    lt.ycx(pmi.ycx()).ycx(adSlot);
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J804lGxA==", "b9oMhROTecKOf8NUgAI=", "V+EskSK4SsaDQtI=", 215);
                    adSlot.toString();
                }
            }
        }
    }

    public static boolean ycx(AdSlot adSlot) {
        Map<String, Object> requestExtraMap;
        return (adSlot == null || (requestExtraMap = adSlot.getRequestExtraMap()) == null || requestExtraMap.get("is_from_m") != Boolean.TRUE) ? false : true;
    }
}
