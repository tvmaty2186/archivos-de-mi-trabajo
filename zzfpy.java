package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfpy {
    final Runnable zza;
    final long zzb;
    ScheduledFuture zzc;
    final /* synthetic */ zzfpz zzd;

    public zzfpy(zzfpz zzfpzVar, Runnable runnable, long j) {
        Objects.requireNonNull(zzfpzVar);
        this.zzd = zzfpzVar;
        this.zza = runnable;
        this.zzb = j;
    }
}
