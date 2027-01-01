package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgrn implements zzgri {
    private final zzgsw zza;

    public zzgrn(zzgsw zzgswVar) {
        this.zza = zzgswVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zza(zzgil zzgilVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zzb(zzgil zzgilVar) {
        if (zzgilVar == null || zzgilVar.equals(zzgil.zzi())) {
            this.zza.zzb(20204);
            return false;
        }
        if (zzavq.zza((short) zzgilVar.zzb().zza().zza(), zzgilVar.zzb().zza().zzb(), zzavx.zza())) {
            return true;
        }
        this.zza.zzb(20206);
        return false;
    }
}
