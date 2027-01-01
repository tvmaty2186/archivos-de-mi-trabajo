package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfws extends TimerTask {
    final /* synthetic */ zzfwt zza;
    final /* synthetic */ Timer zzb;
    final /* synthetic */ zzfwu zzc;

    public zzfws(zzfwu zzfwuVar, zzfwt zzfwtVar, Timer timer) {
        this.zza = zzfwtVar;
        this.zzb = timer;
        Objects.requireNonNull(zzfwuVar);
        this.zzc = zzfwuVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.zzc.zzh().zzb();
        this.zza.zza(true);
        this.zzb.cancel();
    }
}
