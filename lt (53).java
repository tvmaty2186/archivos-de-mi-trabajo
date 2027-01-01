package com.bytedance.sdk.component.zb.ycx.zb;

import android.support.v4.media.session.PlaybackStateCompat;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class lt {
    static lud ycx;
    static long zb;

    private lt() {
    }

    public static void ycx(lud ludVar) {
        if (ludVar.lt != null || ludVar.ul != null) {
            gx8.c();
            return;
        }
        if (ludVar.dj) {
            return;
        }
        synchronized (lt.class) {
            try {
                long j = zb;
                if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    return;
                }
                zb = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                ludVar.lt = ycx;
                ludVar.sya = 0;
                ludVar.zb = 0;
                ycx = ludVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static lud ycx() {
        synchronized (lt.class) {
            lud ludVar = ycx;
            if (ludVar != null) {
                ycx = ludVar.lt;
                ludVar.lt = null;
                zb -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return ludVar;
            }
            return new lud();
        }
    }
}
