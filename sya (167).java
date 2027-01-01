package com.bykv.vk.openvk.ycx.ycx.ycx;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private static ea dj = null;
    private static String sya = null;
    public static boolean ycx = false;
    private static Context zb;

    public static boolean dj() {
        return ycx;
    }

    public static ea sya() {
        if (dj == null) {
            ea.ycx ycxVar = new ea.ycx("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            dj = ycxVar.ycx(10000L, timeUnit).zb(10000L, timeUnit).sya(10000L, timeUnit).ycx();
        }
        return dj;
    }

    public static void ycx(Context context, String str) {
        zb = context;
        sya = str;
    }

    public static String zb() {
        if (TextUtils.isEmpty(sya)) {
            try {
                File file = new File(ycx().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                sya = file.getAbsolutePath();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7U=", "becpkAyfZsmGQ9A=", "XOs5owq4bMikT9FcmR20HlLqKJontXs=", 40);
            }
        }
        return sya;
    }

    public static Context ycx() {
        return zb;
    }

    public static void ycx(ea eaVar) {
        dj = eaVar;
    }
}
