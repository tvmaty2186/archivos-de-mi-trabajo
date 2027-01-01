package com.bytedance.sdk.openadsdk.component.dj;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.dy.ycx.sya;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static void ycx() {
        Map<String, ?> all;
        if (com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx()) {
            try {
                SharedPreferences sharedPreferencesYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(pmi.ycx(), "abnormal_close_file");
                if (sharedPreferencesYcx != null && (all = sharedPreferencesYcx.getAll()) != null && !all.isEmpty()) {
                    HashSet hashSet = new HashSet(all.keySet());
                    final String string = new JSONObject(all).toString();
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    dj.ycx("ad_show_detail", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.dj.ycx.2
                        @Override // com.bytedance.sdk.openadsdk.dy.zb
                        public sya ycx() throws Exception {
                            return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("ad_show_detail").zb(string);
                        }
                    });
                    zb(hashSet);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OQ==", "X+shlBqObNePWMM=", 94);
                htf.ycx("AbnormalCloseReport", "delayReport exception", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zb(int i2) {
        try {
            File fileYcx = com.bytedance.sdk.openadsdk.core.settings.sya.ycx();
            fileYcx.getAbsolutePath();
            fileYcx.exists();
            if (!fileYcx.exists()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray(new String(ul.dj(fileYcx)));
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                if (jSONObject2.getInt("code_id") == i2) {
                    jSONObject.putOpt("ad_slot_conf", jSONObject2);
                }
            }
            jSONObject.putOpt("abtest", zb());
            jSONObject.putOpt("app_common_config", ycx(String.valueOf(i2)));
            return jSONObject.toString();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OQ==", "XOs5pgaofc6OTcQ=", 188);
            return null;
        }
    }

    public static void ycx(final tn tnVar, final int i2) {
        if (com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx()) {
            try {
                dj.ycx("ad_show_detail", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.dj.ycx.1
                    @Override // com.bytedance.sdk.openadsdk.dy.zb
                    public sya ycx() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("request_id", tnVar.ac());
                        jSONObject.putOpt("creative_info", tnVar.ybg());
                        jSONObject.putOpt("dynamic_show_type", Integer.valueOf(i2));
                        jSONObject.putOpt("settings", ycx.zb(tnVar.ksy()));
                        jSONObject.putOpt("strategy", lud.ycx());
                        return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("ad_show_detail").zb(jSONObject.toString());
                    }
                });
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OQ==", "Ses9mhGo", 59);
                htf.ycx("AbnormalCloseReport", "report exception", th);
            }
        }
    }

    public static void ycx(tn tnVar) {
        if (tnVar == null) {
            return;
        }
        zb((Set<String>) Collections.singleton("abnormal_close_key".concat(String.valueOf(tnVar.ac()))));
    }

    private static String ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return pmi.dj().uh(str).optString("app_common_config");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OQ==", "XOs5tBOsSsiNR9hTrx6uLlLp", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
            return null;
        }
    }

    public static void zb(final tn tnVar, final int i2) {
        if (com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx()) {
            yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("save_ad_detail") { // from class: com.bytedance.sdk.openadsdk.component.dj.ycx.3
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject;
                    String str;
                    JSONObject jSONObject2;
                    String str2;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        String strAc = tnVar.ac();
                        jSONObject3.putOpt("request_id", strAc);
                        jSONObject3.putOpt("creative_info", tnVar.ybg());
                        jSONObject3.putOpt("dynamic_show_type", Integer.valueOf(i2));
                        jSONObject3.putOpt("settings", ycx.zb(tnVar.ksy()));
                        jSONObject3.putOpt("strategy", lud.ycx());
                        jSONObject3.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
                        SharedPreferences sharedPreferencesYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(pmi.ycx(), "abnormal_close_file");
                        if (sharedPreferencesYcx == null) {
                            ycx.zb("abnormal_close_key".concat(String.valueOf(strAc)), jSONObject3.toString());
                            return;
                        }
                        Map<String, ?> all = sharedPreferencesYcx.getAll();
                        if (all.size() >= com.bytedance.sdk.openadsdk.tn.ycx.ycx.zb()) {
                            String str3 = null;
                            long j = Long.MAX_VALUE;
                            for (Map.Entry<String, ?> entry : all.entrySet()) {
                                String key = entry.getKey();
                                try {
                                    jSONObject2 = jSONObject3;
                                    str2 = strAc;
                                    try {
                                        long jOptLong = new JSONObject((String) entry.getValue()).optLong("timestamp", Long.MAX_VALUE);
                                        if (jOptLong < j) {
                                            str3 = key;
                                            j = jOptLong;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OdFQ", "Sfsj", 139);
                                        htf.ycx("AbnormalCloseReport", "parse entry json error", th);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    jSONObject2 = jSONObject3;
                                    str2 = strAc;
                                }
                                strAc = str2;
                                jSONObject3 = jSONObject2;
                            }
                            jSONObject = jSONObject3;
                            str = strAc;
                            if (str3 != null) {
                                ycx.zb((Set<String>) Collections.singleton(str3));
                            }
                        } else {
                            jSONObject = jSONObject3;
                            str = strAc;
                        }
                        ycx.zb("abnormal_close_key".concat(String.valueOf(str)), jSONObject.toString());
                    } catch (Throwable th3) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OdFQ", "Sfsj", 149);
                        htf.ycx("AbnormalCloseReport", "save exception", th3);
                    }
                }
            });
        }
    }

    private static String zb() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("version", pmi.dj().jw());
            jSONObject.putOpt(TJAdUnitConstants.String.BEACON_PARAMS, pmi.dj().bhi());
            return jSONObject.toString();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/JlyIc=", "euwjmhGxaMujRthOiSOlOFT8OQ==", "XOs5tAGobNSUadhTihin", 200);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(String str, String str2) {
        SharedPreferences sharedPreferencesYcx;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (sharedPreferencesYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(pmi.ycx(), "abnormal_close_file")) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(final Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        set.toString();
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("remove_entries_from_sp") { // from class: com.bytedance.sdk.openadsdk.component.dj.ycx.4
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences sharedPreferencesYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx(pmi.ycx(), "abnormal_close_file");
                if (sharedPreferencesYcx == null) {
                    return;
                }
                SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    editorEdit.remove((String) it.next());
                }
                editorEdit.apply();
            }
        });
    }
}
