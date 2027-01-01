package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface zzub extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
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

    @Override // java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    zu5 submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    zu5 submit(Runnable runnable, Object obj);

    @Override // java.util.concurrent.ExecutorService, com.google.ads.interactivemedia.v3.internal.zzub
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    zu5 submit(Callable callable);
}
