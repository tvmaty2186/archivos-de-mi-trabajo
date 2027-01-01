package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbbh implements Runnable {
    final /* synthetic */ zzbbi zza;

    public zzbbh(zzbbi zzbbiVar) {
        Objects.requireNonNull(zzbbiVar);
        this.zza = zzbbiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        zzbbi zzbbiVar = this.zza;
        if (zzbbiVar.zzb != null) {
            return;
        }
        synchronized (zzbbi.zzd) {
            if (zzbbiVar.zzb != null) {
                return;
            }
            boolean z = false;
            try {
                zBooleanValue = ((Boolean) zzbjr.zzdC.zze()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zzbbi.zza = zzgbu.zzb(this.zza.zzb().zza, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z = zBooleanValue;
            this.zza.zzb = Boolean.valueOf(z);
            zzbbi.zzd.open();
        }
    }
}
