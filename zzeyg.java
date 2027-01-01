package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeyg {
    public final zu5 zza;
    private final long zzb;
    private final Clock zzc;

    public zzeyg(zu5 zu5Var, long j, Clock clock) {
        this.zza = zu5Var;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
