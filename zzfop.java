package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfop implements zzhed {
    final /* synthetic */ zzfos zza;
    final /* synthetic */ zzfou zzb;

    public zzfop(zzfou zzfouVar, zzfos zzfosVar) {
        this.zza = zzfosVar;
        Objects.requireNonNull(zzfouVar);
        this.zzb = zzfouVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfou zzfouVar = this.zzb;
        synchronized (zzfouVar) {
            zzfouVar.zzf(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfou zzfouVar = this.zzb;
        synchronized (zzfouVar) {
            try {
                zzfouVar.zzf(null);
                zzfouVar.zze().addFirst(this.zza);
                if (zzfouVar.zzg() == 1) {
                    zzfouVar.zzd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
