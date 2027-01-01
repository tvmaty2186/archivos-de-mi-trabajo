package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzzs {
    private int zza;
    private final SparseArray zzb;
    private final zzdu zzc;

    public zzzs(zzdu zzduVar) {
        this.zzb = new SparseArray();
        this.zzc = zzduVar;
        this.zza = -1;
    }

    public final Object zza(int i2) {
        SparseArray sparseArray;
        if (this.zza == -1) {
            this.zza = 0;
        }
        while (true) {
            int i3 = this.zza;
            if (i3 <= 0 || i2 >= this.zzb.keyAt(i3)) {
                break;
            }
            this.zza--;
        }
        while (true) {
            int i4 = this.zza;
            sparseArray = this.zzb;
            if (i4 >= sparseArray.size() - 1 || i2 < sparseArray.keyAt(this.zza + 1)) {
                break;
            }
            this.zza++;
        }
        return sparseArray.valueAt(this.zza);
    }

    public final void zzb(int i2, Object obj) {
        if (this.zza == -1) {
            zzgvz.zzh(this.zzb.size() == 0);
            this.zza = 0;
        }
        SparseArray sparseArray = this.zzb;
        if (sparseArray.size() > 0) {
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            zzgvz.zza(i2 >= iKeyAt);
            if (iKeyAt == i2) {
                this.zzc.zza(sparseArray.valueAt(sparseArray.size() - 1));
            }
        }
        sparseArray.append(i2, obj);
    }

    public final Object zzc() {
        SparseArray sparseArray = this.zzb;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public final void zzd(int i2) {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i3 >= sparseArray.size() - 1) {
                return;
            }
            int i4 = i3 + 1;
            if (i2 < sparseArray.keyAt(i4)) {
                return;
            }
            this.zzc.zza(sparseArray.valueAt(i3));
            sparseArray.removeAt(i3);
            int i5 = this.zza;
            if (i5 > 0) {
                this.zza = i5 - 1;
            }
            i3 = i4;
        }
    }

    public final void zze(int i2) {
        SparseArray sparseArray = this.zzb;
        for (int size = sparseArray.size() - 1; size >= 0 && i2 < sparseArray.keyAt(size); size--) {
            this.zzc.zza(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        this.zza = sparseArray.size() > 0 ? Math.min(this.zza, sparseArray.size() - 1) : -1;
    }

    public final void zzf() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i2 >= sparseArray.size()) {
                this.zza = -1;
                sparseArray.clear();
                return;
            } else {
                this.zzc.zza(sparseArray.valueAt(i2));
                i2++;
            }
        }
    }

    public final boolean zzg() {
        return this.zzb.size() == 0;
    }

    public zzzs() {
        this(zzzr.zza);
    }
}
