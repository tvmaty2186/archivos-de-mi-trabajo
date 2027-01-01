package defpackage;

import androidx.concurrent.futures.a;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w2 implements zu5 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));
    public static final Logger e = Logger.getLogger(w2.class.getName());
    public static final rv f;
    public static final Object g;
    public volatile Object a;
    public volatile r2 b;
    public volatile v2 c;

    static {
        rv u2Var;
        try {
            u2Var = new s2(AtomicReferenceFieldUpdater.newUpdater(v2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(v2.class, v2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(w2.class, v2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(w2.class, r2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(w2.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            u2Var = new u2();
        }
        f = u2Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    public static void d(w2 w2Var) {
        v2 v2Var;
        r2 r2Var;
        do {
            v2Var = w2Var.c;
        } while (!f.i(w2Var, v2Var, v2.c));
        while (v2Var != null) {
            Thread thread = v2Var.a;
            if (thread != null) {
                v2Var.a = null;
                LockSupport.unpark(thread);
            }
            v2Var = v2Var.b;
        }
        w2Var.b();
        do {
            r2Var = w2Var.b;
        } while (!f.g(w2Var, r2Var, r2.d));
        r2 r2Var2 = null;
        while (r2Var != null) {
            r2 r2Var3 = r2Var.c;
            r2Var.c = r2Var2;
            r2Var2 = r2Var;
            r2Var = r2Var3;
        }
        while (r2Var2 != null) {
            r2 r2Var4 = r2Var2.c;
            Runnable runnable = r2Var2.a;
            if (runnable instanceof t2) {
                js1.r(runnable);
                throw null;
            }
            e(runnable, r2Var2.b);
            r2Var2 = r2Var4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof q2) {
            Throwable th = ((q2) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a) {
            throw new ExecutionException(((a) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object g(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(objG == this ? "this future" : String.valueOf(objG));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // defpackage.zu5
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        r2 r2Var = this.b;
        r2 r2Var2 = r2.d;
        if (r2Var != r2Var2) {
            r2 r2Var3 = new r2(runnable, executor);
            do {
                r2Var3.c = r2Var;
                if (f.g(this, r2Var, r2Var3)) {
                    return;
                } else {
                    r2Var = this.b;
                }
            } while (r2Var != r2Var2);
        }
        e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        q2 q2Var;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            q2Var = new q2(z, new CancellationException("Future.cancel() was called."));
        } else {
            q2Var = z ? q2.c : q2.d;
        }
        if (!f.h(this, obj, q2Var)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Object obj;
        v2 v2Var = v2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            m53.f();
            return null;
        }
        Object obj2 = this.a;
        if (obj2 != null) {
            return f(obj2);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            v2 v2Var2 = this.c;
            if (v2Var2 != v2Var) {
                v2 v2Var3 = new v2();
                obj = null;
                while (true) {
                    rv rvVar = f;
                    rvVar.f0(v2Var3, v2Var2);
                    if (rvVar.i(this, v2Var2, v2Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(v2Var3);
                                m53.f();
                                return null;
                            }
                            Object obj3 = this.a;
                            if (obj3 != null) {
                                return f(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(v2Var3);
                        break;
                    }
                    v2Var2 = this.c;
                    if (v2Var2 == v2Var) {
                    }
                }
            }
            return f(this.a);
        }
        obj = null;
        while (nanos > 0) {
            Object obj4 = this.a;
            if (obj4 != null) {
                return f(obj4);
            }
            if (Thread.interrupted()) {
                m53.f();
                return obj;
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbR = ij6.r(j, "Waited ", " ");
        sbR.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbR.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(js1.i(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(v2 v2Var) {
        v2Var.a = null;
        while (true) {
            v2 v2Var2 = this.c;
            if (v2Var2 == v2.c) {
                return;
            }
            v2 v2Var3 = null;
            while (v2Var2 != null) {
                v2 v2Var4 = v2Var2.b;
                if (v2Var2.a != null) {
                    v2Var3 = v2Var2;
                } else if (v2Var3 != null) {
                    v2Var3.b = v2Var4;
                    if (v2Var3.a == null) {
                    }
                } else if (!f.i(this, v2Var2, v2Var4)) {
                }
                v2Var2 = v2Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof q2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public boolean j(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.h(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    public boolean k(Throwable th) {
        if (!f.h(this, null, new a(th))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof q2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e2) {
                strH = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                js1.s(sb, "PENDING, info=[", strH, "]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        v2 v2Var = v2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return f(obj2);
            }
            v2 v2Var2 = this.c;
            if (v2Var2 != v2Var) {
                v2 v2Var3 = new v2();
                do {
                    rv rvVar = f;
                    rvVar.f0(v2Var3, v2Var2);
                    if (rvVar.i(this, v2Var2, v2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(v2Var3);
                                m53.f();
                                return null;
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    v2Var2 = this.c;
                } while (v2Var2 != v2Var);
            }
            return f(this.a);
        }
        m53.f();
        return null;
    }
}
