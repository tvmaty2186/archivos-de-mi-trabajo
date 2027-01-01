package com.bykv.vk.openvk.ycx.ycx.zb;

import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.ycx.zb;
import com.bytedance.sdk.openadsdk.oty.sya;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static int dj = 10;
    private static int fby = 8192;
    private static boolean jc = true;
    private static boolean jw = false;
    private static boolean lt = false;
    private static zb lud = null;
    public static int sya = 10;
    private static int ul = 1;
    public static int ycx = 50;
    public static int zb = 10;

    public static int dj() {
        return sya;
    }

    public static boolean fby() {
        return jc;
    }

    public static boolean jw() {
        return jw;
    }

    public static int lt() {
        return ul;
    }

    public static int lud() {
        return dj;
    }

    public static int sya() {
        return zb;
    }

    public static int ul() {
        return fby;
    }

    public static void ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            lt = jSONObject.optInt("check_moov", 0) == 1;
            ul = jSONObject.optInt("new_media_source", 1);
            fby = jSONObject.optInt("read_buffer_size_k", 8) * 1024;
            jw = jSONObject.optBoolean("ena_glo_ca", jw);
            jc = jSONObject.optBoolean("set_dep", jc);
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxg==", "duspnAKfZsmGQ9A=", "SOs5pQ+9cMKSadhTihin", 85);
        }
    }

    public static boolean zb(String str) {
        return lt && str != null && str.endsWith(".mp4");
    }

    public static int zb() {
        return ycx;
    }

    public static void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            ycx = jSONObject.optInt("splash", 50);
            zb = jSONObject.optInt("reward", 10);
            sya = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            dj = iOptInt;
            if (ycx < 0) {
                ycx = 50;
            }
            if (zb < 0) {
                zb = 10;
            }
            if (sya < 0) {
                sya = 10;
            }
            if (iOptInt < 0) {
                dj = 10;
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxg==", "duspnAKfZsmGQ9A=", "SOs5tgK/YcKjRdlbhRaKO1Tg", 69);
            th.getMessage();
        }
    }

    public static void ycx(zb zbVar) {
        lud = zbVar;
    }

    public static void ycx() {
        zb zbVar = lud;
        if (zbVar != null) {
            zbVar.dj();
        }
    }
}
