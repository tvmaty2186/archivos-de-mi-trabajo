package com.bytedance.sdk.openadsdk.core.ok;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.lud;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.pgl.ssdk.ces.out.PglSSManager;
import defpackage.k5c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static boolean ycx = false;

    public static long dj() {
        if (pmi.dj().duz()) {
            return zb.zb().lt();
        }
        return 0L;
    }

    public static String lt() {
        if (pmi.dj().duz()) {
            return zb.zb().dj();
        }
        return null;
    }

    public static int lud() {
        if (pmi.dj().duz()) {
            return zb.zb().ul();
        }
        return 6;
    }

    public static String sya() {
        return pmi.dj().duz() ? zb.zb().lud() : "";
    }

    public static void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (!pmi.dj().duz()) {
                jSONObject.put("pglx", "6");
                return;
            }
            ycx();
            if (lud() != 0) {
                jSONObject.put("pglx", String.valueOf(lud()));
                return;
            }
            jSONObject.put("sec_did", zb.zb().dj());
            String strYcx = lud.ycx(jSONObject.toString());
            Map<String, String> mapYcx = zb.zb().ycx("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", strYcx != null ? strYcx.getBytes() : new byte[0]);
            if (mapYcx == null || mapYcx.size() <= 0) {
                jSONObject.put("pglx", "8");
            } else {
                for (String str : mapYcx.keySet()) {
                    jSONObject.put(str, mapYcx.get(str));
                }
                jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                jSONObject.put("pangle_m", strYcx);
            }
            jSONObject.put("ec", zb.zb().lt());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "aOsupge3QcKMWtJPuQWpJA==", "WecpkQqybvOPQdJToQKzLFDdJJIN", 186);
            htf.sya("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", "7");
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "aOsupge3QcKMWtJPuQWpJA==", "WecpkQqybvOPQdJToQKzLFDdJJIN", 190);
            }
        }
    }

    public static void zb(String str) {
        if (TextUtils.isEmpty(str) || !pmi.dj().duz()) {
            return;
        }
        zb.zb().zb(str);
    }

    public static void zb() {
        if (pmi.dj().duz()) {
            zb.zb().ycx();
        }
    }

    public static void ycx(String str) {
        if (pmi.dj().duz()) {
            zb.zb().ycx(str);
        }
    }

    public static void ycx(Map<String, Object> map) {
        if (pmi.dj().duz()) {
            zb.zb().ycx(map);
        }
    }

    public static void ycx(tn tnVar, String str) {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        Object obj;
        if (pmi.dj().duz()) {
            HashMap mapM = k5c.m("ad_sdk_version", BuildConfig.VERSION_NAME, "au_show", str);
            if (tnVar != null) {
                String strAc = tnVar.ac();
                String strOptString = "-1";
                if (!TextUtils.isEmpty(strAc)) {
                    mapM.put("request_id", strAc);
                } else {
                    mapM.put("request_id", "-1");
                }
                try {
                    long j = -1;
                    if (tnVar.pu() != null) {
                        jOptLong = tnVar.pu().optLong("ad_id", -1L);
                        jOptLong2 = tnVar.pu().optLong("rit", -1L);
                        jOptLong3 = tnVar.pu().optLong("ad_slot_type", -1L);
                        strOptString = tnVar.pu().optString("ad_type", "-1");
                    } else {
                        jOptLong = -1;
                        jOptLong2 = -1;
                        jOptLong3 = -1;
                    }
                    mapM.put("ad_id", Long.valueOf(jOptLong));
                    mapM.put("rit", Long.valueOf(jOptLong2));
                    mapM.put("ad_slot_type", Long.valueOf(jOptLong3));
                    mapM.put("ad_type", strOptString);
                    Map<String, Object> mapAb = tnVar.ab();
                    if (mapAb != null && (obj = mapAb.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j = Long.parseLong(obj.toString());
                    }
                    mapM.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j));
                    zb.zb().ycx(PglSSManager.REPORT_SCENE_ADSHOW, mapM);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "aOsupge3QcKMWtJPuQWpJA==", "Ses9mhGoWsKDY9lbgw==", 114);
                }
            }
        }
    }

    public static Map<String, String> ycx(String str, String str2) {
        if (pmi.dj().duz()) {
            return zb.zb().ycx(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void ycx(MotionEvent motionEvent) {
        if (pmi.dj().duz()) {
            zb.zb().ycx(motionEvent);
        }
    }

    public static void ycx() {
        if (!ycx && pmi.dj().duz()) {
            zb.zb();
            ycx = zb.zb().sya();
        }
    }
}
