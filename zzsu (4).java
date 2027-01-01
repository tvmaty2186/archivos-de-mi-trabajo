package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzsu extends AbstractExecutorService implements zzub, AutoCloseable {
    @Override // com.google.ads.interactivemedia.v3.internal.zzub, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new zzun(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (zu5) super.submit(runnable);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zza */
    public final zu5 submit(Runnable runnable) {
        return (zu5) super.submit(runnable);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zzb */
    public final zu5 submit(Runnable runnable, Object obj) {
        return (zu5) super.submit(runnable, obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zzc */
    public final zu5 submit(Callable callable) {
        return (zu5) super.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return zzun.zze(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (zu5) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    public final /* synthetic */ Future submit(Callable callable) {
        return (zu5) super.submit(callable);
    }
}
