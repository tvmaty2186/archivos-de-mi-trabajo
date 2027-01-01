package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanl implements zzanr {
    private final zzahb zza;
    private final zzaha zzb;
    private long zzc = -1;
    private long zzd = -1;

    public zzanl(zzahb zzahbVar, zzaha zzahaVar) {
        this.zza = zzahbVar;
        this.zzb = zzahaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    public final long zza(zzagp zzagpVar) {
        long j = this.zzd;
        if (j < 0) {
            return -1L;
        }
        this.zzd = -1L;
        return -(j + 2);
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    public final void zzb(long j) {
        long[] jArr = this.zzb.zza;
        this.zzd = jArr[zzfq.zzo(jArr, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzanr
    public final zzahr zzc() {
        zzgvz.zzh(this.zzc != -1);
        return new zzagz(this.zza, this.zzc);
    }

    public final void zzd(long j) {
        this.zzc = j;
    }
}
