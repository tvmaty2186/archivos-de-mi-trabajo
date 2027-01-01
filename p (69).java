package com.mbridge.msdk.thrid.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class p {

    @Nullable
    static o a;
    static long b;

    private p() {
    }

    public static void a(o oVar) {
        if (oVar.f != null || oVar.g != null) {
            gx8.c();
            return;
        }
        if (oVar.d) {
            return;
        }
        synchronized (p.class) {
            try {
                long j = b + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                if (j > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    return;
                }
                b = j;
                oVar.f = a;
                oVar.c = 0;
                oVar.b = 0;
                a = oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static o a() {
        synchronized (p.class) {
            try {
                o oVar = a;
                if (oVar != null) {
                    a = oVar.f;
                    oVar.f = null;
                    b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    return oVar;
                }
                return new o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
