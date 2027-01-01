package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznw {
    private final zzs zza;
    private final SparseArray zzb;

    public zznw(zzs zzsVar, SparseArray sparseArray) {
        this.zza = zzsVar;
        SparseArray sparseArray2 = new SparseArray(zzsVar.zzb());
        for (int i2 = 0; i2 < zzsVar.zzb(); i2++) {
            int iZzc = zzsVar.zzc(i2);
            zznv zznvVar = (zznv) sparseArray.get(iZzc);
            zznvVar.getClass();
            sparseArray2.append(iZzc, zznvVar);
        }
        this.zzb = sparseArray2;
    }

    public final zznv zza(int i2) {
        zznv zznvVar = (zznv) this.zzb.get(i2);
        zznvVar.getClass();
        return zznvVar;
    }

    public final boolean zzb(int i2) {
        return this.zza.zza(i2);
    }

    public final int zzc() {
        return this.zza.zzb();
    }

    public final int zzd(int i2) {
        return this.zza.zzc(i2);
    }
}
