package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdwb implements zzhed {
    final /* synthetic */ zzflq zza;
    final /* synthetic */ zzflt zzb;
    final /* synthetic */ zzcuo zzc;
    final /* synthetic */ zzdwi zzd;

    public zzdwb(zzdwi zzdwiVar, zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        this.zza = zzflqVar;
        this.zzb = zzfltVar;
        this.zzc = zzcuoVar;
        Objects.requireNonNull(zzdwiVar);
        this.zzd = zzdwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcly zzclyVar = (zzcly) obj;
        zzflq zzflqVar = this.zza;
        zzclyVar.zzaD(zzflqVar, this.zzb);
        zzcnx zzcnxVarZzP = zzclyVar.zzP();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlS)).booleanValue() && zzcnxVarZzP != null) {
            zzcuo zzcuoVar = this.zzc;
            zzdwi zzdwiVar = this.zzd;
            zzcnxVarZzP.zzd(zzcuoVar, zzdwiVar.zzm(), zzdwiVar.zzn());
            zzcnxVarZzP.zze(zzcuoVar, zzdwiVar.zzm(), zzdwiVar.zzl());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpd)).booleanValue() || zzcnxVarZzP == null) {
            return;
        }
        zzcnxVarZzP.zzb(zzflqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }
}
