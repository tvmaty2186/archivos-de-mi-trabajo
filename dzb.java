package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dzb extends ThreadPoolExecutor implements AutoCloseable {
    public static volatile dzb b;
    public final /* synthetic */ int a = 0;

    public /* synthetic */ dzb(int i2, int i3, long j, TimeUnit timeUnit, BlockingQueue blockingQueue) {
        super(i2, i3, j, timeUnit, blockingQueue);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        switch (this.a) {
            case 0:
                if (this != ForkJoinPool.commonPool() && !(zIsTerminated = isTerminated())) {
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
                break;
            default:
                if (this != ForkJoinPool.commonPool() && !(zIsTerminated2 = isTerminated())) {
                    shutdown();
                    boolean z2 = false;
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused2) {
                            if (!z2) {
                                shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
        }
    }

    public /* synthetic */ dzb(int i2, int i3, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i2, i3, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }
}
