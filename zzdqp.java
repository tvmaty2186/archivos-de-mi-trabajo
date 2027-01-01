package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdqp implements zzhed {
    final /* synthetic */ String zza = "Google";
    final /* synthetic */ zzdqz zzb;

    public zzdqp(zzdqz zzdqzVar, String str, boolean z) {
        Objects.requireNonNull(zzdqzVar);
        this.zzb = zzdqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgF)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdqz zzdqzVar = this.zzb;
        zzdqzVar.zzZ().zzo((zzcly) obj);
        String str = this.zza;
        zzcha zzchaVarZzY = zzdqzVar.zzZ().zzY();
        zzemy zzemyVarZzL = zzdqzVar.zzL(str, true);
        if (zzemyVarZzL != null && zzchaVarZzY != null) {
            zzchaVarZzY.zzc(zzemyVarZzL);
        } else if (zzchaVarZzY != null) {
            zzchaVarZzY.cancel(false);
        }
    }
}
