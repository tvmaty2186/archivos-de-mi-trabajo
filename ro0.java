package defpackage;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ro0 {
    public static final ro0 d = new ro0();
    public final ExecutorService a;
    public final ScheduledExecutorService b;
    public final qo0 c;

    public ro0() {
        ExecutorService executorServiceNewCachedThreadPool;
        String property = System.getProperty("java.runtime.name");
        if (property == null ? false : property.toLowerCase(Locale.US).contains("android")) {
            ql qlVar = ql.b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ql.c, ql.d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorServiceNewCachedThreadPool = threadPoolExecutor;
        } else {
            executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        }
        this.a = executorServiceNewCachedThreadPool;
        this.b = Executors.newSingleThreadScheduledExecutor();
        qo0 qo0Var = new qo0(0);
        qo0Var.b = new ThreadLocal();
        this.c = qo0Var;
    }
}
