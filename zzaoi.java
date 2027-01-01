package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaoi implements zzagr {
    private final zzagr zzb;
    private final zzaof zzc;
    private final SparseArray zzd = new SparseArray();
    private boolean zze;

    public zzaoi(zzagr zzagrVar, zzaof zzaofVar) {
        this.zzb = zzagrVar;
        this.zzc = zzaofVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final zzaia zzt(int i2, int i3) {
        if (i3 != 3 && i3 != 5) {
            this.zze = true;
        }
        if (i3 != 3) {
            return this.zzb.zzt(i2, i3);
        }
        SparseArray sparseArray = this.zzd;
        zzaok zzaokVar = (zzaok) sparseArray.get(i2);
        if (zzaokVar != null) {
            return zzaokVar;
        }
        zzaok zzaokVar2 = new zzaok(this.zzb.zzt(i2, 3), this.zzc);
        sparseArray.put(i2, zzaokVar2);
        return zzaokVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzw() {
        this.zzb.zzw();
        if (!this.zze) {
            return;
        }
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzd;
            if (i2 >= sparseArray.size()) {
                return;
            }
            ((zzaok) sparseArray.valueAt(i2)).zzf(true);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzx(zzahr zzahrVar) {
        this.zzb.zzx(zzahrVar);
    }
}
