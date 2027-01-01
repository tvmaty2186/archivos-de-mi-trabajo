package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zztl extends zztk {
    private final zu5 zza;

    public zztl(zu5 zu5Var) {
        zu5Var.getClass();
        this.zza = zu5Var;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, com.google.ads.interactivemedia.v3.internal.zzss, defpackage.zu5
    public final void addListener(Runnable runnable, Executor executor) {
        this.zza.addListener(runnable, executor);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.zza.cancel(z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.zza.get();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, java.util.concurrent.Future
    public final boolean isDone() {
        return this.zza.isDone();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.zza.get(j, timeUnit);
    }
}
