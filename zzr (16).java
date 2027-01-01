package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzr {
    private final SparseBooleanArray zza = new SparseBooleanArray();
    private boolean zzb;

    public final zzr zza(int i2) {
        zzgvz.zzh(!this.zzb);
        this.zza.append(i2, true);
        return this;
    }

    public final zzr zzb(int... iArr) {
        for (int i2 : iArr) {
            zza(i2);
        }
        return this;
    }

    public final zzs zzc() {
        zzgvz.zzh(!this.zzb);
        this.zzb = true;
        return new zzs(this.zza, null);
    }
}
