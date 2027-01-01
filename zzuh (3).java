package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzuh {
    public static Executor zza() {
        return zzti.INSTANCE;
    }

    public static zzub zzb(ExecutorService executorService) {
        if (executorService instanceof zzub) {
            return (zzub) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzug((ScheduledExecutorService) executorService) : new zzuc(executorService);
    }

    public static Executor zzc(final Executor executor, final zzsr zzsrVar) {
        executor.getClass();
        return executor == zzti.INSTANCE ? executor : new Executor() { // from class: com.google.ads.interactivemedia.v3.internal.zzud
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                zzuh.zze(executor, zzsrVar, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zze(Executor executor, zzsr zzsrVar, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e) {
            zzsrVar.zzb(e);
        }
    }
}
