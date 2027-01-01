package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahk implements zzahr {
    private final zzei zza;
    private final zzei zzb;
    private long zzc;

    public zzahk(long[] jArr, long[] jArr2, long j) {
        int length = jArr.length;
        int length2 = jArr2.length;
        zzgvz.zza(length == length2);
        if (length2 <= 0 || jArr2[0] <= 0) {
            this.zza = new zzei(length2);
            this.zzb = new zzei(length2);
        } else {
            int i2 = length2 + 1;
            zzei zzeiVar = new zzei(i2);
            this.zza = zzeiVar;
            zzei zzeiVar2 = new zzei(i2);
            this.zzb = zzeiVar2;
            zzeiVar.zza(0L);
            zzeiVar2.zza(0L);
        }
        this.zza.zzb(jArr);
        this.zzb.zzb(jArr2);
        this.zzc = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return this.zzb.zzd() > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzei zzeiVar = this.zzb;
        if (zzeiVar.zzd() == 0) {
            zzahs zzahsVar = zzahs.zza;
            return new zzahp(zzahsVar, zzahsVar);
        }
        int iZzp = zzfq.zzp(zzeiVar, j, true, true);
        long jZzc = zzeiVar.zzc(iZzp);
        zzei zzeiVar2 = this.zza;
        zzahs zzahsVar2 = new zzahs(jZzc, zzeiVar2.zzc(iZzp));
        if (zzahsVar2.zzb == j || iZzp == zzeiVar.zzd() - 1) {
            return new zzahp(zzahsVar2, zzahsVar2);
        }
        int i2 = iZzp + 1;
        return new zzahp(zzahsVar2, new zzahs(zzeiVar.zzc(i2), zzeiVar2.zzc(i2)));
    }
}
