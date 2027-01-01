package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhh implements Runnable {
    final /* synthetic */ zzhi zza;

    public zzhh(zzhi zzhiVar) {
        Objects.requireNonNull(zzhiVar);
        this.zza = zzhiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        zzhi zzhiVar = this.zza;
        if (zzhiVar.zzb != null) {
            return;
        }
        synchronized (zzhi.zzd) {
            if (zzhiVar.zzb != null) {
                return;
            }
            boolean z = false;
            try {
                zBooleanValue = ((Boolean) zzlv.zzi.zzc()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zzhi.zza = zzor.zzb(this.zza.zzb().zza, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z = zBooleanValue;
            this.zza.zzb = Boolean.valueOf(z);
            zzhi.zzd.open();
        }
    }
}
