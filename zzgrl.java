package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgrl implements zzgri {
    private final zzgsw zza;
    private final long zzb;

    public zzgrl(zzgff zzgffVar, zzgsw zzgswVar, long j) {
        this.zza = zzgswVar;
        this.zzb = j;
    }

    private static boolean zzc(zzgil zzgilVar) {
        return zzavq.zza((short) zzgilVar.zzb().zza().zza(), zzgilVar.zzb().zza().zzb(), zzavx.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zza(zzgil zzgilVar) {
        if (zzgilVar == null || zzgilVar.equals(zzgil.zzi())) {
            this.zza.zzb(20202);
            return true;
        }
        if (!zzc(zzgilVar)) {
            this.zza.zzb(20205);
            return true;
        }
        boolean z = zzgilVar.zzb().zzc() - System.currentTimeMillis() <= this.zzb;
        if (z) {
            this.zza.zzb(20203);
        }
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzgri
    public final boolean zzb(zzgil zzgilVar) {
        if (zzgilVar == null || zzgilVar.equals(zzgil.zzi())) {
            this.zza.zzb(20204);
            return false;
        }
        if (zzc(zzgilVar)) {
            return true;
        }
        this.zza.zzb(20206);
        return false;
    }
}
