package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gec extends wec {
    public static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    public jec d;
    public jec e;
    public final PriorityBlockingQueue f;
    public final LinkedBlockingQueue g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final iec f2856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final iec f2857i;
    public final Object j;
    public final Semaphore k;

    public gec(oec oecVar) {
        super(oecVar);
        this.j = new Object();
        this.k = new Semaphore(2);
        this.f = new PriorityBlockingQueue();
        this.g = new LinkedBlockingQueue();
        this.f2856h = new iec(this, "Thread death: Uncaught exception on worker thread");
        this.f2857i = new iec(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // defpackage.ve
    public final void I() {
        if (Thread.currentThread() == this.d) {
            return;
        }
        j2b.h("Call expected from worker thread");
    }

    @Override // defpackage.wec
    public final boolean L() {
        return false;
    }

    public final Object M(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            zzl().R(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                zzj().j.a("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            zzj().j.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final mec N(Callable callable) {
        J();
        Preconditions.checkNotNull(callable);
        mec mecVar = new mec(this, callable, false);
        if (Thread.currentThread() != this.d) {
            P(mecVar);
            return mecVar;
        }
        if (!this.f.isEmpty()) {
            zzj().j.a("Callable skipped the worker queue.");
        }
        mecVar.run();
        return mecVar;
    }

    public final void O(Runnable runnable) {
        J();
        Preconditions.checkNotNull(runnable);
        mec mecVar = new mec(this, runnable, false, "Task exception on network thread");
        synchronized (this.j) {
            try {
                this.g.add(mecVar);
                jec jecVar = this.e;
                if (jecVar == null) {
                    jec jecVar2 = new jec(this, "Measurement Network", this.g);
                    this.e = jecVar2;
                    jecVar2.setUncaughtExceptionHandler(this.f2857i);
                    this.e.start();
                } else {
                    synchronized (jecVar.a) {
                        jecVar.a.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void P(mec mecVar) {
        synchronized (this.j) {
            try {
                this.f.add(mecVar);
                jec jecVar = this.d;
                if (jecVar == null) {
                    jec jecVar2 = new jec(this, "Measurement Worker", this.f);
                    this.d = jecVar2;
                    jecVar2.setUncaughtExceptionHandler(this.f2856h);
                    this.d.start();
                } else {
                    synchronized (jecVar.a) {
                        jecVar.a.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final mec Q(Callable callable) {
        J();
        Preconditions.checkNotNull(callable);
        mec mecVar = new mec(this, callable, true);
        if (Thread.currentThread() == this.d) {
            mecVar.run();
            return mecVar;
        }
        P(mecVar);
        return mecVar;
    }

    public final void R(Runnable runnable) {
        J();
        Preconditions.checkNotNull(runnable);
        P(new mec(this, runnable, false, "Task exception on worker thread"));
    }

    public final void S(Runnable runnable) {
        J();
        Preconditions.checkNotNull(runnable);
        P(new mec(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean T() {
        return Thread.currentThread() == this.d;
    }

    public final void U() {
        if (Thread.currentThread() == this.e) {
            return;
        }
        j2b.h("Call expected from network thread");
    }
}
