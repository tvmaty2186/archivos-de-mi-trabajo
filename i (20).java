package io.adjoe.core.net;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public static final ExecutorService a;
    public static final ExecutorService b;
    public static final q6 c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = Executors.newFixedThreadPool(iAvailableProcessors, new x("io"));
        b = Executors.newSingleThreadExecutor(new x("diskIO"));
        Executors.newScheduledThreadPool(iAvailableProcessors, new x("scheduled"));
        c = new q6();
    }
}
