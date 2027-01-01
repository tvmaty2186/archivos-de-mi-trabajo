package com.google.android.gms.internal.pal;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzagf extends zzage implements Serializable, zzagd {
    private volatile long zza;

    public zzagf(long j) {
        this.zza = j;
    }

    @Override // com.google.android.gms.internal.pal.zzagd
    public final long zzd() {
        return this.zza;
    }
}
