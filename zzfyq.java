package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfyq {
    private static Context zza;
    private static volatile zzfwp zzb;

    public static void zza(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            zza = applicationContext;
            if (applicationContext == null) {
                zza = context;
            }
        }
        zzb = null;
    }

    public static zzfwp zzb() {
        if (zzb == null && zza != null) {
            zzc();
        }
        return zzb == null ? zzfwp.OTHER : zzb;
    }

    private static synchronized void zzc() {
        zzfwp zzfwpVar;
        try {
            if (zza == null || zzb != null) {
                return;
            }
            try {
                int i2 = zza.getResources().getConfiguration().uiMode & 15;
                if (i2 != 1) {
                    zzfwpVar = i2 != 4 ? zzfwp.OTHER : zzfwp.CTV;
                } else {
                    zzfwpVar = zzfwp.MOBILE;
                }
                zzb = zzfwpVar;
            } catch (RuntimeException unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
