package com.google.android.gms.internal.measurement;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgv {

    @Nullable
    private static zzgy zza;

    public static synchronized zzgy zza() {
        try {
            if (zza == null) {
                zza(new zzgx());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private static synchronized void zza(zzgy zzgyVar) {
        if (zza == null) {
            zza = zzgyVar;
        } else {
            throw new IllegalStateException("init() already called");
        }
    }
}
