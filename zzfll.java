package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfll implements zzevc {
    final /* synthetic */ zzfln zza;

    public zzfll(zzfln zzflnVar) {
        Objects.requireNonNull(zzflnVar);
        this.zza = zzflnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzfln zzflnVar = this.zza;
        synchronized (zzflnVar) {
            zzflnVar.zzw(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfln zzflnVar = this.zza;
        zzdwx zzdwxVar = (zzdwx) obj;
        synchronized (zzflnVar) {
            try {
                zzflnVar.zzw(zzdwxVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeI)).booleanValue()) {
                    zzdwxVar.zzh().zza = zzflnVar.zzu();
                }
                zzflnVar.zzv().zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
