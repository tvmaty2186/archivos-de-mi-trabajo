package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcus implements zzdef {
    private final zzflt zza;
    private final zzfmb zzb;
    private final zzftt zzc;
    private final zzftx zzd;

    public zzcus(zzfmb zzfmbVar, zzftx zzftxVar, zzftt zzfttVar) {
        this.zzb = zzfmbVar;
        this.zzd = zzftxVar;
        this.zzc = zzfttVar;
        this.zza = zzfmbVar.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zzd.zza(this.zzc.zza(this.zzb, null, false, "", "", this.zza.zza, null, null), null);
    }
}
