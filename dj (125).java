package com.bytedance.adsdk.ugeno.fby;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dj {

    @SuppressLint({"StaticFieldLeak"})
    private static Context sya;
    private static String ycx;
    private static Resources zb;

    private static int ycx(Context context, String str, String str2) {
        if (zb == null) {
            zb = context.getResources();
        }
        return zb.getIdentifier(str, str2, ycx(context));
    }

    public static int zb(Context context, String str) {
        return ycx(context, str, "drawable");
    }

    private static String ycx(Context context) {
        if (ycx == null) {
            ycx = context.getPackageName();
        }
        return ycx;
    }

    public static void ycx(String str) {
        ycx = str;
    }

    public static int ycx(Context context, String str) {
        return ycx(context, str, "raw");
    }
}
