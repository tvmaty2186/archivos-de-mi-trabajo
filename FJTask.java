package java8.util.concurrent;

import androidx.core.app.NotificationCompat;
import defpackage.kd4;
import defpackage.lva;
import defpackage.m53;
import defpackage.mi3;
import defpackage.qi3;
import defpackage.ui3;
import defpackage.wi3;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Constructor;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FJTask<V> implements Future<V>, Serializable {
    static final int CANCELLED = -1073741824;
    static final int DONE_MASK = -268435456;
    static final int EXCEPTIONAL = Integer.MIN_VALUE;
    static final int NORMAL = -268435456;
    static final int SIGNAL = 65536;
    static final int SMASK = 65535;
    public static final d[] a = new d[32];
    public static final ReentrantLock b = new ReentrantLock();
    public static final ReferenceQueue c = new ReferenceQueue();
    public static final Unsafe d;
    public static final long e;
    private static final long serialVersionUID = -7721805057305804111L;
    volatile int status;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AdaptedCallable<T> extends FJTask<T> implements RunnableFuture<T> {
        private static final long serialVersionUID = 2838392045355241008L;
        final Callable<? extends T> callable;
        T result;

        public AdaptedCallable(Callable<? extends T> callable) {
            callable.getClass();
            this.callable = callable;
        }

        @Override // java8.util.concurrent.FJTask
        public final boolean exec() {
            try {
                this.result = this.callable.call();
                return true;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                kd4.k(e2);
                return false;
            }
        }

        @Override // java8.util.concurrent.FJTask
        public final T getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        @Override // java8.util.concurrent.FJTask
        public final void setRawResult(T t) {
            this.result = t;
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + this.callable + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AdaptedRunnable<T> extends FJTask<T> implements RunnableFuture<T> {
        private static final long serialVersionUID = 5232453952276885070L;
        T result;
        final Runnable runnable;

        public AdaptedRunnable(Runnable runnable, T t) {
            runnable.getClass();
            this.runnable = runnable;
            this.result = t;
        }

        @Override // java8.util.concurrent.FJTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java8.util.concurrent.FJTask
        public final T getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        @Override // java8.util.concurrent.FJTask
        public final void setRawResult(T t) {
            this.result = t;
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + this.runnable + "]";
        }
    }

    static {
        Unsafe unsafe = lva.a;
        d = unsafe;
        try {
            e = unsafe.objectFieldOffset(FJTask.class.getDeclaredField(NotificationCompat.CATEGORY_STATUS));
        } catch (Exception e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static final void cancelIgnoringExceptions(FJTask<?> fJTask) {
        if (fJTask == null || fJTask.status < 0) {
            return;
        }
        try {
            fJTask.cancel(false);
        } catch (Throwable unused) {
        }
    }

    public static void g() {
        while (true) {
            Reference referencePoll = c.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof d) {
                int i2 = ((d) referencePoll).d & 31;
                d[] dVarArr = a;
                d dVar = dVarArr[i2];
                d dVar2 = null;
                while (dVar != null) {
                    d dVar3 = dVar.b;
                    if (dVar == referencePoll) {
                        if (dVar2 != null) {
                            dVar2.b = dVar3;
                            break;
                        } else {
                            dVarArr[i2] = dVar3;
                            break;
                        }
                    }
                    dVar2 = dVar;
                    dVar = dVar3;
                }
            }
        }
    }

    public static final void helpExpungeStaleExceptions() {
        ReentrantLock reentrantLock = b;
        if (reentrantLock.tryLock()) {
            try {
                g();
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        if (object != null) {
            Throwable th = (Throwable) object;
            if ((recordExceptionalCompletion(th) & (-268435456)) == Integer.MIN_VALUE) {
                internalPropagateException(th);
            }
        }
    }

    public static void rethrow(Throwable th) {
        qi3 qi3Var = c.k;
        throw th;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getException());
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return (k(CANCELLED) & (-268435456)) == CANCELLED;
    }

    public final boolean compareAndSetForkJoinTaskTag(short s, short s2) {
        while (true) {
            int i2 = this.status;
            if (((short) i2) != s) {
                return false;
            }
            FJTask<V> fJTask = this;
            if (d.compareAndSwapInt(fJTask, e, i2, (65535 & s2) | ((-65536) & i2))) {
                return true;
            }
            this = fJTask;
        }
    }

    public void completeExceptionally(Throwable th) {
        if (!(th instanceof RuntimeException) && !(th instanceof Error)) {
            th = new RuntimeException(th);
        }
        if ((recordExceptionalCompletion(th) & (-268435456)) == Integer.MIN_VALUE) {
            internalPropagateException(th);
        }
    }

    public final int d() {
        int length;
        int i2 = this.status;
        if (i2 < 0) {
            return i2;
        }
        Thread threadCurrentThread = Thread.currentThread();
        if (!(threadCurrentThread instanceof wi3)) {
            return h();
        }
        wi3 wi3Var = (wi3) threadCurrentThread;
        b bVar = wi3Var.b;
        int i3 = bVar.f;
        int i4 = bVar.g;
        FJTask[] fJTaskArr = bVar.f3385h;
        if (fJTaskArr != null && i3 != i4 && (length = fJTaskArr.length) > 0) {
            int i5 = i4 - 1;
            if (mi3.a(b.k, fJTaskArr, (((long) ((length - 1) & i5)) << b.n) + ((long) b.m), this)) {
                bVar.g = i5;
                ui3.b();
                int iDoExec = doExec();
                if (iDoExec < 0) {
                    return iDoExec;
                }
            }
        }
        return wi3Var.a.a(bVar, this, 0L);
    }

    public final int doExec() {
        int i2 = this.status;
        if (i2 >= 0) {
            try {
                if (exec()) {
                    return k(-268435456);
                }
            } catch (Throwable th) {
                int iRecordExceptionalCompletion = recordExceptionalCompletion(th);
                if (((-268435456) & iRecordExceptionalCompletion) == Integer.MIN_VALUE) {
                    internalPropagateException(th);
                }
                return iRecordExceptionalCompletion;
            }
        }
        return i2;
    }

    public abstract boolean exec();

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        FJTask<V> fJTask;
        int i2;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            m53.f();
            return null;
        }
        int iDoExec = this.status;
        if (iDoExec < 0 || nanos <= 0) {
            fJTask = this;
        } else {
            long jNanoTime = System.nanoTime() + nanos;
            if (jNanoTime == 0) {
                jNanoTime = 1;
            }
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread instanceof wi3) {
                wi3 wi3Var = (wi3) threadCurrentThread;
                iDoExec = wi3Var.a.a(wi3Var.b, this, jNanoTime);
            } else {
                iDoExec = c.m.h0(this) ? doExec() : 0;
                if (iDoExec >= 0) {
                    while (true) {
                        i2 = this.status;
                        if (i2 < 0) {
                            break;
                        }
                        long jNanoTime2 = jNanoTime - System.nanoTime();
                        if (jNanoTime2 <= 0) {
                            break;
                        }
                        long j2 = jNanoTime2 / 1000000;
                        if (j2 > 0) {
                            FJTask<V> fJTask2 = this;
                            if (d.compareAndSwapInt(fJTask2, e, i2, i2 | 65536)) {
                                synchronized (fJTask2) {
                                    try {
                                        if (fJTask2.status >= 0) {
                                            fJTask2.wait(j2);
                                        } else {
                                            fJTask2.notifyAll();
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            this = fJTask2;
                        }
                    }
                    fJTask = this;
                    iDoExec = i2;
                }
            }
            fJTask = this;
        }
        if (iDoExec >= 0) {
            iDoExec = fJTask.status;
        }
        int i3 = iDoExec & (-268435456);
        if (i3 == -268435456) {
            return fJTask.getRawResult();
        }
        if (i3 == CANCELLED) {
            throw new CancellationException();
        }
        if (i3 != Integer.MIN_VALUE) {
            throw new TimeoutException();
        }
        throw new ExecutionException(fJTask.j());
    }

    public final Throwable getException() {
        int i2 = this.status & (-268435456);
        if (i2 >= -268435456) {
            return null;
        }
        return i2 == CANCELLED ? new CancellationException() : j();
    }

    public abstract V getRawResult();

    public final int h() {
        boolean z = false;
        int iDoExec = c.m.h0(this) ? doExec() : 0;
        if (iDoExec < 0 || (iDoExec = this.status) < 0) {
            return iDoExec;
        }
        int i2 = iDoExec;
        while (true) {
            FJTask<V> fJTask = this;
            if (d.compareAndSwapInt(fJTask, e, i2, i2 | 65536)) {
                synchronized (fJTask) {
                    if (fJTask.status >= 0) {
                        try {
                            fJTask.wait(0L);
                        } catch (InterruptedException unused) {
                            z = true;
                        }
                    } else {
                        fJTask.notifyAll();
                    }
                }
            }
            i2 = fJTask.status;
            if (i2 < 0) {
                break;
            }
            this = fJTask;
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return i2;
    }

    public final int i() throws InterruptedException {
        if (Thread.interrupted()) {
            m53.f();
            return 0;
        }
        int iDoExec = this.status;
        if (iDoExec >= 0) {
            iDoExec = c.m.h0(this) ? doExec() : 0;
            if (iDoExec >= 0) {
                while (true) {
                    int i2 = this.status;
                    if (i2 < 0) {
                        return i2;
                    }
                    FJTask<V> fJTask = this;
                    if (d.compareAndSwapInt(fJTask, e, i2, i2 | 65536)) {
                        synchronized (fJTask) {
                            try {
                                if (fJTask.status >= 0) {
                                    fJTask.wait(0L);
                                } else {
                                    fJTask.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    this = fJTask;
                }
            }
        }
        return iDoExec;
    }

    public final void internalWait(long j) {
        int i2 = this.status;
        if (i2 < 0 || !d.compareAndSwapInt(this, e, i2, i2 | 65536)) {
            return;
        }
        synchronized (this) {
            if (this.status >= 0) {
                try {
                    wait(j);
                } catch (InterruptedException unused) {
                }
            } else {
                notifyAll();
            }
        }
    }

    public final V invoke() {
        int iDoExec = doExec();
        if (iDoExec >= 0) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread instanceof wi3) {
                wi3 wi3Var = (wi3) threadCurrentThread;
                iDoExec = wi3Var.a.a(wi3Var.b, this, 0L);
            } else {
                iDoExec = h();
            }
        }
        int i2 = iDoExec & (-268435456);
        if (i2 != -268435456) {
            if (i2 == CANCELLED) {
                throw new CancellationException();
            }
            if (i2 == Integer.MIN_VALUE) {
                rethrow(j());
            }
        }
        return getRawResult();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return (this.status & (-268435456)) == CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.status < 0;
    }

    public final Throwable j() {
        Throwable th;
        int iIdentityHashCode = System.identityHashCode(this);
        ReentrantLock reentrantLock = b;
        reentrantLock.lock();
        try {
            g();
            d dVar = a[iIdentityHashCode & 31];
            while (dVar != null && dVar.get() != this) {
                dVar = dVar.b;
            }
            reentrantLock.unlock();
            if (dVar == null || (th = dVar.a) == null) {
                return null;
            }
            if (dVar.c != Thread.currentThread().getId()) {
                try {
                    Constructor<?> constructor = null;
                    for (Constructor<?> constructor2 : th.getClass().getConstructors()) {
                        Class<?>[] parameterTypes = constructor2.getParameterTypes();
                        if (parameterTypes.length == 0) {
                            constructor = constructor2;
                        } else if (parameterTypes.length == 1 && parameterTypes[0] == Throwable.class) {
                            return (Throwable) constructor2.newInstance(th);
                        }
                    }
                    if (constructor != null) {
                        Throwable th2 = (Throwable) constructor.newInstance(null);
                        th2.initCause(th);
                        return th2;
                    }
                } catch (Exception unused) {
                }
            }
            return th;
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    public final int k(int i2) {
        while (true) {
            int i3 = this.status;
            if (i3 < 0) {
                return i3;
            }
            FJTask<V> fJTask = this;
            if (d.compareAndSwapInt(fJTask, e, i3, i3 | i2)) {
                if ((i3 >>> 16) == 0) {
                    return i2;
                }
                synchronized (fJTask) {
                    fJTask.notifyAll();
                }
                return i2;
            }
            this = fJTask;
        }
    }

    public final void quietlyJoin() {
        d();
    }

    public final int recordExceptionalCompletion(Throwable th) {
        int i2 = this.status;
        if (i2 < 0) {
            return i2;
        }
        int iIdentityHashCode = System.identityHashCode(this);
        ReentrantLock reentrantLock = b;
        reentrantLock.lock();
        try {
            g();
            d[] dVarArr = a;
            int i3 = iIdentityHashCode & 31;
            for (d dVar = dVarArr[i3]; dVar != null; dVar = dVar.b) {
                if (dVar.get() == this) {
                    return k(Integer.MIN_VALUE);
                }
            }
            dVarArr[i3] = new d(this, th, dVarArr[i3], c);
            return k(Integer.MIN_VALUE);
        } finally {
            reentrantLock.unlock();
        }
    }

    public abstract void setRawResult(V v);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AdaptedRunnableAction extends FJTask<Void> implements RunnableFuture<Void> {
        private static final long serialVersionUID = 5232453952276885070L;
        final Runnable runnable;

        public AdaptedRunnableAction(Runnable runnable) {
            runnable.getClass();
            this.runnable = runnable;
        }

        @Override // java8.util.concurrent.FJTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + this.runnable + "]";
        }

        @Override // java8.util.concurrent.FJTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java8.util.concurrent.FJTask
        public final void setRawResult(Void r1) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class RunnableExecuteAction extends FJTask<Void> {
        private static final long serialVersionUID = 5232453952276885070L;
        final Runnable runnable;

        public RunnableExecuteAction(Runnable runnable) {
            runnable.getClass();
            this.runnable = runnable;
        }

        @Override // java8.util.concurrent.FJTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java8.util.concurrent.FJTask
        public void internalPropagateException(Throwable th) {
            FJTask.rethrow(th);
        }

        @Override // java8.util.concurrent.FJTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java8.util.concurrent.FJTask
        public final void setRawResult(Void r1) {
        }
    }

    public void internalPropagateException(Throwable th) {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        int iD = (Thread.currentThread() instanceof wi3 ? d() : i()) & (-268435456);
        if (iD == CANCELLED) {
            throw new CancellationException();
        }
        if (iD != Integer.MIN_VALUE) {
            return getRawResult();
        }
        throw new ExecutionException(j());
    }
}
