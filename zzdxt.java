package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdxt {
    private final Context zza;
    private final zzbbo zzb;
    private final zzbky zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbiq zzf;
    private final zzdhd zzg;
    private final zzemc zzh;
    private final zzfmn zzi;
    private final zzeaw zzj;
    private final zzcny zzk;

    public zzdxt(zzcmo zzcmoVar, Context context, zzbbo zzbboVar, zzbky zzbkyVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbiq zzbiqVar, zzdhd zzdhdVar, zzemc zzemcVar, zzfmn zzfmnVar, zzeaw zzeawVar, zzcny zzcnyVar) {
        this.zza = context;
        this.zzb = zzbboVar;
        this.zzc = zzbkyVar;
        this.zzd = versionInfoParcel;
        this.zze = zzaVar;
        this.zzf = zzbiqVar;
        this.zzg = zzdhdVar;
        this.zzh = zzemcVar;
        this.zzi = zzfmnVar;
        this.zzj = zzeawVar;
        this.zzk = zzcnyVar;
    }

    public final zzcly zza(com.google.android.gms.ads.internal.client.zzr zzrVar, zzflq zzflqVar, zzflt zzfltVar) throws zzcmn {
        zzcoj zzcojVarZza = zzcoj.zza(zzrVar);
        String str = zzrVar.zza;
        zzdxi zzdxiVar = new zzdxi(this);
        zzbbo zzbboVar = this.zzb;
        zzemc zzemcVar = this.zzh;
        zzcly zzclyVarZza = zzcmo.zza(this.zza, zzcojVarZza, str, false, false, zzbboVar, this.zzc, this.zzd, null, zzdxiVar, this.zze, this.zzf, zzflqVar, zzfltVar, zzemcVar, this.zzi, this.zzj);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqc)).booleanValue()) {
            this.zzk.zza(zzclyVarZza.zzD());
        }
        return zzclyVarZza;
    }

    public final /* synthetic */ zzdhd zzb() {
        return this.zzg;
    }
}
