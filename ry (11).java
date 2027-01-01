package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private static boolean dj;
    private static String sya;
    private static String ycx;
    private static String zb;

    private static Context dj(Context context) {
        return context == null ? pmi.ycx() : context;
    }

    private static void lt(Context context) {
        if (dj(context) == null) {
            return;
        }
        String strZb = sya.ycx().zb("abcd", (String) null);
        if (TextUtils.isEmpty(strZb)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strZb);
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 3) {
                String strSya = com.bytedance.sdk.component.utils.ycx.sya(strOptString);
                if (TextUtils.isEmpty(strSya)) {
                    return;
                }
                ycx = new JSONObject(strSya).optString("abcd");
                ycx();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuoYgQqweg==", "UuAkgSe1bQ==", 127);
        }
    }

    @SuppressLint({"HardwareIds"})
    private static void lud(Context context) {
        if (dj || dj(context) == null) {
            return;
        }
        zb = String.valueOf(Build.TIME);
        sya = sya.ycx().zb("uuid", (String) null);
        dj = true;
    }

    public static String sya(Context context) {
        if (TextUtils.isEmpty(sya) && !dj) {
            synchronized (ry.class) {
                try {
                    if (!dj) {
                        lud(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sya;
    }

    public static void ycx(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(ycx)) {
                ycx = str;
            }
            ycx();
        }
        if (TextUtils.isEmpty(ycx)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ok.sya.zb(ycx);
        ok.ycx(ycx);
    }

    public static String zb() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            return Locale.SIMPLIFIED_CHINESE.toString().equals(string) ? "zh" : "zh-Hant";
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuoYgQqweg==", "XOs5phqvfcKNZtZTiwShL14=", 183);
            return "";
        }
    }

    public static String ycx(Context context) {
        if (!TextUtils.isEmpty(ycx)) {
            return ycx;
        }
        lt(context);
        return ycx;
    }

    public static void ycx() {
        if (TextUtils.isEmpty(ycx)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("update_did") { // from class: com.bytedance.sdk.openadsdk.core.ry.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", ry.ycx);
                    sya.ycx().ycx("abcd", com.bytedance.sdk.component.utils.ycx.ycx(jSONObject).toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuoYgQqweoPR", "Sfsj", 143);
                }
            }
        });
    }

    public static String zb(Context context) {
        if (zb == null && !dj) {
            synchronized (ry.class) {
                try {
                    if (!dj) {
                        lud(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }
}
