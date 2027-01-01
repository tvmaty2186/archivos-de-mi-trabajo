package com.bytedance.sdk.component.lt.ycx.zb;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.lt.ycx.ul;
import com.bytedance.sdk.component.lt.ycx.ycx.lud;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    public static boolean dj() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.lud())) ? false : true;
    }

    public static boolean lt() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.lt())) ? false : true;
    }

    public static boolean lud() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.sya())) ? false : true;
    }

    public static boolean sya() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.dj())) ? false : true;
    }

    public static boolean ycx() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.ycx())) ? false : true;
    }

    private static long zb(int i2, Context context) {
        if (context == null) {
            return i2;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long jMaxMemory = (runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (runtime.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i2, 10) : Math.min((jFreeMemory / 2) * 10, i2);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i2, 10) : Math.min(j * 10, i2);
    }

    public static long ycx(int i2, Context context) {
        return zb(i2, context);
    }

    public static boolean zb() {
        lud ludVarSya = ul.lt().sya();
        return (ludVarSya == null || TextUtils.isEmpty(ludVarSya.zb())) ? false : true;
    }
}
