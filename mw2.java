package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mw2 {
    public ThreadPoolExecutor c;
    public int a = 64;
    public int b = 5;
    public final ArrayDeque d = new ArrayDeque();
    public final ArrayDeque e = new ArrayDeque();
    public final ArrayDeque f = new ArrayDeque();

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.c == null) {
                this.c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory(Util.okHttpName + " Dispatcher", false));
            }
            threadPoolExecutor = this.c;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public final void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.a;
        }
        d();
    }

    public final void c(RealCall.AsyncCall asyncCall) {
        asyncCall.getCallsPerHost().decrementAndGet();
        b(this.e, asyncCall);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077 A[LOOP:1: B:27:0x0075->B:28:0x0077, LOOP_END] */
    public final void d() {
        int size;
        int i2;
        if (Util.assertionsEnabled && Thread.holdsLock(this)) {
            o52.i("Thread ", Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.d.iterator();
                it.getClass();
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall = (RealCall.AsyncCall) it.next();
                    if (this.e.size() >= this.a) {
                        break;
                    }
                    if (asyncCall.getCallsPerHost().get() < this.b) {
                        it.remove();
                        asyncCall.getCallsPerHost().incrementAndGet();
                        arrayList.add(asyncCall);
                        this.e.add(asyncCall);
                    }
                }
                synchronized (this) {
                    this.e.size();
                    this.f.size();
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    ((RealCall.AsyncCall) arrayList.get(i2)).executeOn(a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Unit unit = Unit.a;
        size = arrayList.size();
        while (i2 < size) {
            ((RealCall.AsyncCall) arrayList.get(i2)).executeOn(a());
        }
    }

    public final void e(int i2) {
        if (i2 < 1) {
            gha.i(dv9.h("max < 1: ", i2));
            return;
        }
        synchronized (this) {
            this.b = i2;
            Unit unit = Unit.a;
        }
        d();
    }
}
