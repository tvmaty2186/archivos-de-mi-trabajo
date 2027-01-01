package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ae3 extends zd3 implements sc2 {
    public final Executor b;

    public ae3(Executor executor) {
        Method method;
        this.b = executor;
        Method method2 = mm1.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = mm1.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.sc2
    public final void a(long j, zz0 zz0Var) {
        Executor executor = this.b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            s5 s5Var = new s5(this, 24, zz0Var, false);
            CoroutineContext coroutineContext = zz0Var.e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(s5Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationExceptionA = e94.a("The task was rejected", e);
                xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
                if (xh5Var != null) {
                    xh5Var.h(cancellationExceptionA);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            zz0Var.z(new mz0(scheduledFutureSchedule));
        } else {
            v72.k.a(j, zz0Var);
        }
    }

    @Override // defpackage.sc2
    public final dx2 c(long j, qda qdaVar, CoroutineContext coroutineContext) {
        Executor executor = this.b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(qdaVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationExceptionA = e94.a("The task was rejected", e);
                xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
                if (xh5Var != null) {
                    xh5Var.h(cancellationExceptionA);
                }
            }
        }
        return scheduledFutureSchedule != null ? new cx2(scheduledFutureSchedule) : v72.k.c(j, qdaVar, coroutineContext);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            this.b.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationExceptionA = e94.a("The task was rejected", e);
            xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
            if (xh5Var != null) {
                xh5Var.h(cancellationExceptionA);
            }
            pa2 pa2Var = ow2.a;
            u82.b.d(coroutineContext, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ae3) && ((ae3) obj).b == this.b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b);
    }

    @Override // defpackage.zd3
    public final Executor n0() {
        return this.b;
    }

    @Override // defpackage.ns1
    public final String toString() {
        return this.b.toString();
    }
}
