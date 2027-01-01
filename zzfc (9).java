package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfc {
    public static void zza(String str) {
        if (zze(1)) {
            Log.i("IMASDK", str);
        }
    }

    public static void zzb(String str) {
        zze(2);
    }

    public static void zzc(String str, Throwable th) {
        if (zze(2)) {
            Log.e("IMASDK", str, th);
        }
    }

    public static void zzd(String str) {
        if (zze(2)) {
            Log.e("IMASDK", str);
        }
    }

    private static boolean zze(int i2) {
        return i2 + (-1) > 0;
    }
}
