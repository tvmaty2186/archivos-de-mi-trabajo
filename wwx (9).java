package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wwx {
    private static String dj = null;
    private static boolean lt = false;
    private static boolean lud = false;
    private static Resources sya;

    @SuppressLint({"StaticFieldLeak"})
    private static Context ycx;
    private static String zb;

    public static int dj(Context context, String str) {
        try {
            return ycx(context, str, "drawable");
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "X/wsggK+ZcI=", 106);
            return 0;
        }
    }

    public static int fby(Context context, String str) {
        return ycx(context, str, TtmlNode.ATTR_TTS_COLOR);
    }

    public static int jw(Context context, String str) {
        return ycx(context, str, "anim");
    }

    public static int lt(Context context, String str) {
        return ycx(context, str, "style");
    }

    public static int lud(Context context, String str) {
        return ycx(context, str, "id");
    }

    public static synchronized void sya(Context context) {
        try {
            if (TextUtils.isEmpty(zb)) {
                return;
            }
            lud = true;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "Vu8mkDOwfMCJROVYnx61OljrPg==", 191);
            Log.e("ResourceHelp", "makePluginResources failed", th);
        }
    }

    public static int ul(Context context, String str) {
        return zb(context).getColor(fby(context, str));
    }

    private static int ycx(Context context, String str, String str2) {
        int identifier = zb(context).getIdentifier(str, str2, dj(context));
        if (identifier != 0) {
            return identifier;
        }
        if (lud) {
            return context.getResources().getIdentifier(str, str2, dj(context));
        }
        sya(context);
        return zb(context).getIdentifier(str, str2, dj(context));
    }

    public static Resources zb(Context context) {
        Resources resources = sya;
        if (resources == null) {
            resources = null;
        }
        Context context2 = ycx;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    private static String dj(Context context) {
        if (dj == null) {
            dj = context.getPackageName();
        }
        return dj;
    }

    public static int zb(Context context, String str) {
        return ycx(context, str, "string");
    }

    public static Drawable sya(Context context, String str) {
        try {
            return zb(context).getDrawable(dj(context, str));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "X/wsggK+ZcK0RQ==", 93);
            return null;
        }
    }

    public static void ycx(String str) {
        dj = str;
    }

    public static void ycx(Context context) {
        ycx = context;
    }

    public static String ycx(Context context, String str) {
        return zb(context).getString(zb(context, str));
    }
}
