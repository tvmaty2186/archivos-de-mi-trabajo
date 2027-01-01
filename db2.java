package defpackage;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class db2 {
    public static final ThreadPoolExecutor a;
    public static final ScheduledExecutorService b;
    public static final dzb c;

    static {
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        v92 v92Var = new v92("");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a = new ThreadPoolExecutor(0, 50, 10L, timeUnit, synchronousQueue, v92Var);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new v92("cacheWorkPool"));
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
        b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        dzb dzbVar = new dzb(5, 20, 30L, timeUnit, new ArrayBlockingQueue(20), new v92("HCoreThreadPool"), new q19());
        try {
            if (!dzbVar.allowsCoreThreadTimeOut()) {
                dzbVar.setKeepAliveTime(30L, timeUnit);
                dzbVar.allowCoreThreadTimeOut(true);
            }
        } catch (Exception unused) {
        }
        c = dzbVar;
    }
}
