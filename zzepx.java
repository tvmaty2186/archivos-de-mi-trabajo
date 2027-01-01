package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzepx implements zzhed {
    final /* synthetic */ zzflq zza;
    final /* synthetic */ zzepy zzb;

    public zzepx(zzepy zzepyVar, zzflq zzflqVar) {
        this.zza = zzflqVar;
        Objects.requireNonNull(zzepyVar);
        this.zzb = zzepyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzepy zzepyVar = this.zzb;
        synchronized (zzepyVar) {
            try {
                zzepz zzepzVarZzc = zzepyVar.zzc();
                zzflq zzflqVar = this.zza;
                zzepzVarZzc.zzc(th, zzflqVar);
                zzflq zzflqVarZza = zzepyVar.zzc().zza();
                if (zzflqVar.zzav) {
                    while (zzflqVarZza != null) {
                        zzepyVar.zzb(zzflqVarZza);
                        zzflqVarZza = zzepyVar.zzc().zza();
                    }
                } else if (zzflqVarZza != null) {
                    zzepyVar.zzb(zzflqVarZza);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzepy zzepyVar = this.zzb;
        zzeqp zzeqpVar = (zzeqp) obj;
        synchronized (zzepyVar) {
            try {
                zzepyVar.zzc().zzb(zzeqpVar, this.zza);
                zzflq zzflqVarZza = zzepyVar.zzc().zza();
                if (zzflqVarZza != null) {
                    zzepyVar.zzb(zzflqVarZza);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
