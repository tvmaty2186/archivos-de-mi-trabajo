package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzahq implements zzahr {
    private final long zza;
    private final zzahp zzb;

    public zzahq(long j, long j2) {
        this.zza = j;
        zzahs zzahsVar = j2 == 0 ? zzahs.zza : new zzahs(0L, j2);
        this.zzb = new zzahp(zzahsVar, zzahsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        return this.zzb;
    }
}
