package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhnv {
    final zzhnw zza;
    final long[] zzb;

    public zzhnv(zzhnv zzhnvVar) {
        this.zza = new zzhnw(zzhnvVar.zza);
        this.zzb = Arrays.copyOf(zzhnvVar.zzb, 10);
    }

    public zzhnv() {
        this(new zzhnw(), new long[10]);
    }

    public zzhnv(zzhnw zzhnwVar, long[] jArr) {
        this.zza = zzhnwVar;
        this.zzb = jArr;
    }
}
