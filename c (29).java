package io.adjoe.protection.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class c implements m {
    private static final ExecutorService a;
    private static final ExecutorService b;
    private static final ScheduledExecutorService c;
    private static final n d;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = Executors.newFixedThreadPool(iAvailableProcessors, new e("io"));
        b = Executors.newSingleThreadExecutor(new e("diskIO"));
        c = Executors.newScheduledThreadPool(iAvailableProcessors, new e("scheduled"));
        d = new n();
    }

    public final ExecutorService a() {
        return b;
    }

    public final ExecutorService b() {
        return d;
    }

    public final ExecutorService c() {
        return a;
    }

    public final ScheduledExecutorService d() {
        return c;
    }
}
