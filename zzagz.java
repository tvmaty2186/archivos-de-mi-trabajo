package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagz implements zzahr {
    private final zzahb zza;
    private final long zzb;

    public zzagz(zzahb zzahbVar, long j) {
        this.zza = zzahbVar;
        this.zzb = j;
    }

    private final zzahs zze(long j, long j2) {
        return new zzahs((j * 1000000) / ((long) this.zza.zze), this.zzb + j2);
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzahb zzahbVar = this.zza;
        zzaha zzahaVar = zzahbVar.zzk;
        zzahaVar.getClass();
        long jZzb = zzahbVar.zzb(j);
        long[] jArr = zzahaVar.zza;
        int iZzo = zzfq.zzo(jArr, jZzb, true, false);
        long j2 = iZzo == -1 ? 0L : jArr[iZzo];
        long[] jArr2 = zzahaVar.zzb;
        zzahs zzahsVarZze = zze(j2, iZzo != -1 ? jArr2[iZzo] : 0L);
        if (zzahsVarZze.zzb == j || iZzo == jArr.length - 1) {
            return new zzahp(zzahsVarZze, zzahsVarZze);
        }
        int i2 = iZzo + 1;
        return new zzahp(zzahsVarZze, zze(jArr[i2], jArr2[i2]));
    }
}
