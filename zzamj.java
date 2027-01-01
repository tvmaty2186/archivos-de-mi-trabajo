package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamj implements zzahr {
    private final SparseArray zza;
    private final SparseArray zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    public /* synthetic */ zzamj(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i2, byte[] bArr) {
        this.zza = sparseArray;
        this.zzb = sparseArray2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        SparseArray sparseArray = this.zza;
        int i2 = this.zze;
        long[] jArr = (long[]) sparseArray.get(i2);
        SparseArray sparseArray2 = this.zzb;
        long[] jArr2 = (long[]) sparseArray2.get(i2);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i2);
            jArr2 = (long[]) sparseArray2.get(i2);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            zzahs zzahsVar = new zzahs(0L, this.zzd);
            return new zzahp(zzahsVar, zzahsVar);
        }
        int iZzo = zzfq.zzo(jArr, j, true, true);
        zzahs zzahsVar2 = new zzahs(jArr[iZzo], jArr2[iZzo]);
        return new zzahp(zzahsVar2, zzahsVar2);
    }
}
