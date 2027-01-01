package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaau implements Comparable {
    private final boolean zza;
    private final boolean zzb;

    public zzaau(zzv zzvVar, int i2) {
        this.zza = 1 == (zzvVar.zze & 1);
        this.zzb = zznk.zzad(i2, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaau zzaauVar) {
        return zzgyo.zzg().zzd(this.zzb, zzaauVar.zzb).zzd(this.zza, zzaauVar.zza).zze();
    }
}
