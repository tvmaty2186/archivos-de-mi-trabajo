package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class v72 extends uc3 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final v72 k;
    public static final long l;

    static {
        Long l2;
        v72 v72Var = new v72();
        k = v72Var;
        v72Var.v0(false);
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        l = TimeUnit.MILLISECONDS.toNanos(l2.longValue());
    }

    @Override // defpackage.uc3
    public final void D0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.D0(runnable);
    }

    @Override // defpackage.uc3
    public final Thread H0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(k.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.uc3
    public final void J0(long j, sc3 sc3Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void P0() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            L0();
            notifyAll();
        }
    }

    @Override // defpackage.uc3, defpackage.sc2
    public final dx2 c(long j, qda qdaVar, CoroutineContext coroutineContext) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return b67.a;
        }
        long jNanoTime = System.nanoTime();
        rc3 rc3Var = new rc3(j2 + jNanoTime, qdaVar);
        M0(jNanoTime, rc3Var);
        return rc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xba.a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 == 2 || i2 == 3) {
                    _thread = null;
                    P0();
                    if (I0()) {
                        return;
                    }
                    H0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jZ0 = z0();
                    if (jZ0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = l + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            P0();
                            if (I0()) {
                                return;
                            }
                            H0();
                            return;
                        }
                        if (jZ0 > j2) {
                            jZ0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jZ0 > 0) {
                        int i3 = debugStatus;
                        if (i3 == 2 || i3 == 3) {
                            _thread = null;
                            P0();
                            if (I0()) {
                                return;
                            }
                            H0();
                            return;
                        }
                        LockSupport.parkNanos(this, jZ0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            P0();
            if (!I0()) {
                H0();
            }
            throw th;
        }
    }

    @Override // defpackage.uc3, defpackage.pc3
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.ns1
    public final String toString() {
        return "DefaultExecutor";
    }
}
