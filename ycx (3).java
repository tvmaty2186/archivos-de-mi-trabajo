package com.bytedance.ycx.ycx.zb;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static ExecutorService ycx;

    public static ExecutorService ycx() {
        if (ycx == null) {
            synchronized (ycx.class) {
                try {
                    if (ycx == null) {
                        ycx = new ThreadPoolExecutor(1, 2, 60L, TimeUnit.SECONDS, new PriorityBlockingQueue(), new ThreadFactory() { // from class: com.bytedance.ycx.ycx.zb.ycx.1
                            final AtomicInteger ycx = new AtomicInteger(0);

                            @Override // java.util.concurrent.ThreadFactory
                            public Thread newThread(Runnable runnable) {
                                return new Thread(null, runnable, "ALOG_SA_" + this.ycx.getAndIncrement());
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }
}
