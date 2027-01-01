package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhev extends zzheb implements zzheq {
    private final ScheduledFuture zza;

    public zzhev(zu5 zu5Var, ScheduledFuture scheduledFuture) {
        super(zu5Var);
        this.zza = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzhea, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = zza().cancel(z);
        if (zCancel) {
            this.zza.cancel(z);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.zza.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.zza.getDelay(timeUnit);
    }
}
