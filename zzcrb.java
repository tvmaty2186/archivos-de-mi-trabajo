package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcrb implements zzejb {
    private final zzehh zza;
    private final zzcqc zzb;

    public zzcrb(zzcqc zzcqcVar, zzcqz zzcqzVar, zzehh zzehhVar) {
        this.zzb = zzcqcVar;
        this.zza = zzehhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzejb
    public final zzehi zza() {
        zzcqc zzcqcVar = this.zzb;
        return zzehj.zza(zzcox.zzd(zzcqcVar.zzI()), zzcpn.zzd(zzcqcVar.zzI()), this.zza, zzcbl.zza());
    }
}
