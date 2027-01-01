package java8.util.concurrent;

import defpackage.bj1;
import defpackage.c6;
import defpackage.cj1;
import defpackage.dj1;
import defpackage.ej1;
import defpackage.fj1;
import defpackage.gj1;
import defpackage.hj1;
import defpackage.ij1;
import defpackage.ij6;
import defpackage.kj1;
import defpackage.lva;
import defpackage.m53;
import defpackage.oj0;
import defpackage.opb;
import defpackage.pcc;
import defpackage.v44;
import defpackage.wi3;
import defpackage.zo1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements Future {
    public static final ij1 c = new ij1(null);
    public static final Executor d;
    public static final Unsafe e;
    public static final long f;
    public static final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f3384h;
    public volatile Object a;
    public volatile CompletableFuture$Completion b;

    static {
        d = c.n > 1 ? c.m : new pcc(2);
        Unsafe unsafe = lva.a;
        e = unsafe;
        try {
            f = unsafe.objectFieldOffset(a.class.getDeclaredField("a"));
            g = unsafe.objectFieldOffset(a.class.getDeclaredField("b"));
            f3384h = unsafe.objectFieldOffset(CompletableFuture$Completion.class.getDeclaredField("next"));
        } catch (Exception e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static ij1 d(Object obj, Throwable th) {
        if (!(th instanceof CompletionException)) {
            th = new CompletionException(th);
        } else if (obj instanceof ij1) {
            ij1 ij1Var = (ij1) obj;
            if (th == ij1Var.a) {
                return ij1Var;
            }
        }
        return new ij1((Exception) th);
    }

    public static void f(CompletableFuture$Completion completableFuture$Completion, CompletableFuture$Completion completableFuture$Completion2) {
        e.putOrderedObject(completableFuture$Completion, f3384h, completableFuture$Completion2);
    }

    public static Object j(Object obj) throws ExecutionException, InterruptedException {
        Throwable cause;
        if (obj == null) {
            m53.f();
            return null;
        }
        if (!(obj instanceof ij1)) {
            return obj;
        }
        Throwable th = ((ij1) obj).a;
        if (th == null) {
            return null;
        }
        if (th instanceof CancellationException) {
            throw ((CancellationException) th);
        }
        if ((th instanceof CompletionException) && (cause = th.getCause()) != null) {
            th = cause;
        }
        throw new ExecutionException(th);
    }

    public final void a() {
        CompletableFuture$Completion completableFuture$Completion;
        boolean zA = false;
        while (true) {
            completableFuture$Completion = this.b;
            if (completableFuture$Completion == null || completableFuture$Completion.isLive()) {
                break;
            }
            zA = cj1.a(e, this, g, completableFuture$Completion, completableFuture$Completion.next);
        }
        if (completableFuture$Completion == null || zA) {
            return;
        }
        CompletableFuture$Completion completableFuture$Completion2 = completableFuture$Completion.next;
        CompletableFuture$Completion completableFuture$Completion3 = completableFuture$Completion;
        while (completableFuture$Completion2 != null) {
            CompletableFuture$Completion completableFuture$Completion4 = completableFuture$Completion2.next;
            if (!completableFuture$Completion2.isLive()) {
                bj1.a(e, completableFuture$Completion3, f3384h, completableFuture$Completion2, completableFuture$Completion4);
                return;
            } else {
                completableFuture$Completion3 = completableFuture$Completion2;
                completableFuture$Completion2 = completableFuture$Completion4;
            }
        }
    }

    public final void b(Object obj) {
        Unsafe unsafe = e;
        if (obj == null) {
            obj = c;
        }
        dj1.a(unsafe, this, f, obj);
        h();
    }

    public final void c(Exception exc) {
        ej1.a(e, this, f, new ij1(exc));
        h();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2;
        if (this.a == null) {
            if (ej1.a(e, this, f, new ij1(new CancellationException()))) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        h();
        return z2 || isCancelled();
    }

    public final void e(final v44 v44Var) {
        final a aVar = new a();
        Object obj = this.a;
        final Executor executor = null;
        if (obj == null) {
            o(new CompletableFuture$UniCompletion<T, T>(executor, aVar, this, v44Var) { // from class: java8.util.concurrent.CompletableFuture$UniExceptionally
                v44 fn;

                {
                    this.fn = v44Var;
                }

                @Override // java8.util.concurrent.CompletableFuture$Completion
                public final a tryFire(int i2) {
                    Object obj2;
                    a aVar2;
                    v44 v44Var2;
                    a aVar3 = this.src;
                    if (aVar3 != null && (obj2 = aVar3.a) != null && (aVar2 = this.dep) != null && (v44Var2 = this.fn) != null) {
                        if (aVar2.m(obj2, v44Var2, i2 > 0 ? null : this)) {
                            this.src = null;
                            this.dep = null;
                            this.fn = null;
                            return aVar2.i(aVar3, i2);
                        }
                    }
                    return null;
                }
            });
        } else {
            aVar.m(obj, v44Var, null);
        }
    }

    public final void g(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        if (this.a == null) {
            int i2 = 14;
            final opb opbVar = new opb(kj1.a.schedule(new c6(this, i2), j, timeUnit), i2);
            final a aVar = new a();
            Object obj = this.a;
            final Executor executor = null;
            if (obj == null) {
                o(new CompletableFuture$UniCompletion<T, T>(executor, aVar, this, opbVar) { // from class: java8.util.concurrent.CompletableFuture$UniWhenComplete
                    oj0 fn;

                    {
                        this.fn = opbVar;
                    }

                    @Override // java8.util.concurrent.CompletableFuture$Completion
                    public final a tryFire(int i3) {
                        Object obj2;
                        a aVar2;
                        oj0 oj0Var;
                        a aVar3 = this.src;
                        if (aVar3 != null && (obj2 = aVar3.a) != null && (aVar2 = this.dep) != null && (oj0Var = this.fn) != null) {
                            if (aVar2.n(obj2, oj0Var, i3 > 0 ? null : this)) {
                                this.src = null;
                                this.dep = null;
                                this.fn = null;
                                return aVar2.i(aVar3, i3);
                            }
                        }
                        return null;
                    }
                });
            } else {
                aVar.n(obj, opbVar, null);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws TimeoutException {
        long nanos = timeUnit.toNanos(j);
        Object obj = this.a;
        if (obj == null) {
            long jNanoTime = System.nanoTime() + nanos;
            if (jNanoTime == 0) {
                jNanoTime = 1;
            }
            long j2 = jNanoTime;
            boolean zInterrupted = false;
            long j3 = nanos;
            boolean zL = false;
            CompletableFuture$Signaller completableFuture$Signaller = null;
            Object obj2 = null;
            while (!zInterrupted) {
                zInterrupted = Thread.interrupted();
                if (zInterrupted || (obj2 = this.a) != null || j3 <= 0) {
                    break;
                }
                if (completableFuture$Signaller == null) {
                    CompletableFuture$Signaller completableFuture$Signaller2 = new CompletableFuture$Signaller(true, j3, j2);
                    if (Thread.currentThread() instanceof wi3) {
                        c.n(d, completableFuture$Signaller2);
                    }
                    completableFuture$Signaller = completableFuture$Signaller2;
                } else if (zL) {
                    try {
                        c.r(completableFuture$Signaller);
                        zInterrupted = completableFuture$Signaller.interrupted;
                        j3 = completableFuture$Signaller.nanos;
                    } catch (InterruptedException unused) {
                        zInterrupted = true;
                    }
                } else {
                    zL = l(completableFuture$Signaller);
                }
            }
            if (completableFuture$Signaller != null) {
                completableFuture$Signaller.thread = null;
                if (obj2 == null) {
                    a();
                }
            }
            if (obj2 != null) {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                h();
                obj = obj2;
            } else {
                if (!zInterrupted) {
                    throw new TimeoutException();
                }
                obj = null;
            }
        }
        return j(obj);
    }

    public final void h() {
        a aVar;
        while (true) {
            a aVarTryFire = this;
            while (true) {
                CompletableFuture$Completion completableFuture$Completion = aVarTryFire.b;
                if (completableFuture$Completion != null) {
                    aVar = aVarTryFire;
                } else if (aVarTryFire == this || (completableFuture$Completion = this.b) == null) {
                    return;
                } else {
                    aVar = this;
                }
                CompletableFuture$Completion completableFuture$Completion2 = completableFuture$Completion;
                CompletableFuture$Completion completableFuture$Completion3 = completableFuture$Completion2.next;
                Unsafe unsafe = e;
                CompletableFuture$Completion completableFuture$Completion4 = completableFuture$Completion2;
                if (cj1.a(unsafe, aVar, g, completableFuture$Completion4, completableFuture$Completion3)) {
                    if (completableFuture$Completion3 != null) {
                        if (aVar != this) {
                            while (!l(completableFuture$Completion4)) {
                            }
                        } else {
                            bj1.a(unsafe, completableFuture$Completion4, f3384h, completableFuture$Completion3, null);
                            completableFuture$Completion4 = completableFuture$Completion4;
                        }
                    }
                    aVarTryFire = completableFuture$Completion4.tryFire(-1);
                    if (aVarTryFire == null) {
                        break;
                    }
                }
                aVarTryFire = aVar;
            }
        }
    }

    public final a i(a aVar, int i2) {
        if (aVar != null && aVar.b != null) {
            Object obj = aVar.a;
            if (obj == null) {
                aVar.a();
            }
            if (i2 >= 0 && (obj != null || aVar.a != null)) {
                aVar.h();
            }
        }
        if (this.a == null || this.b == null) {
            return null;
        }
        if (i2 < 0) {
            return this;
        }
        h();
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        Object obj = this.a;
        return (obj instanceof ij1) && (((ij1) obj).a instanceof CancellationException);
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final a k(final zo1 zo1Var) {
        Object obj = this.a;
        final Executor executor = null;
        if (obj == null) {
            final a aVar = new a();
            o(new CompletableFuture$UniCompletion<T, Void>(executor, aVar, this, zo1Var) { // from class: java8.util.concurrent.CompletableFuture$UniAccept
                zo1 fn;

                {
                    this.fn = zo1Var;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x0036  */
                /* JADX WARN: Code duplicated, block: B:35:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java8.util.concurrent.CompletableFuture$Completion
                public final a tryFire(int i2) {
                    Object obj2;
                    a aVar2;
                    zo1 zo1Var2;
                    a aVar3 = this.src;
                    if (aVar3 != null && (obj2 = aVar3.a) != null && (aVar2 = this.dep) != null && (zo1Var2 = this.fn) != null) {
                        if (aVar2.a == null) {
                            if (obj2 instanceof ij1) {
                                Throwable th = ((ij1) obj2).a;
                                if (th != null) {
                                    fj1.a(a.e, aVar2, a.f, a.d(obj2, th));
                                } else {
                                    obj2 = null;
                                    if (i2 <= 0) {
                                        if (!claim()) {
                                        }
                                    }
                                    zo1Var2.accept(obj2);
                                    Unsafe unsafe = a.e;
                                    long j = a.f;
                                    ij1 ij1Var = a.c;
                                    hj1.a(unsafe, aVar2, j);
                                }
                            } else {
                                if (i2 <= 0) {
                                    try {
                                        if (!claim()) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Unsafe unsafe2 = a.e;
                                        long j2 = a.f;
                                        if (!(th instanceof CompletionException)) {
                                            th = new CompletionException(th);
                                        }
                                        fj1.a(unsafe2, aVar2, j2, new ij1(th));
                                    }
                                }
                                zo1Var2.accept(obj2);
                                Unsafe unsafe3 = a.e;
                                long j3 = a.f;
                                ij1 ij1Var2 = a.c;
                                hj1.a(unsafe3, aVar2, j3);
                            }
                        }
                        this.src = null;
                        this.dep = null;
                        this.fn = null;
                        return aVar2.i(aVar3, i2);
                    }
                    return null;
                }
            });
            return aVar;
        }
        a aVar2 = new a();
        if (obj instanceof ij1) {
            Throwable th = ((ij1) obj).a;
            if (th != null) {
                aVar2.a = d(obj, th);
                return aVar2;
            }
            obj = null;
        }
        try {
            zo1Var.accept(obj);
            aVar2.a = c;
            return aVar2;
        } catch (Throwable th2) {
            th = th2;
            if (!(th instanceof CompletionException)) {
                th = new CompletionException(th);
            }
            aVar2.a = new ij1(th);
            return aVar2;
        }
    }

    public final boolean l(CompletableFuture$Completion completableFuture$Completion) {
        CompletableFuture$Completion completableFuture$Completion2 = this.b;
        f(completableFuture$Completion, completableFuture$Completion2);
        return gj1.a(e, this, g, completableFuture$Completion2, completableFuture$Completion);
    }

    public final boolean m(Object obj, v44 v44Var, CompletableFuture$UniExceptionally completableFuture$UniExceptionally) {
        Throwable th;
        if (this.a != null) {
            return true;
        }
        if (completableFuture$UniExceptionally != null) {
            try {
                if (!completableFuture$UniExceptionally.claim()) {
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                Unsafe unsafe = e;
                long j = f;
                if (!(th instanceof CompletionException)) {
                    th = new CompletionException(th);
                }
                fj1.a(unsafe, this, j, new ij1(th));
                return true;
            }
        }
        if (!(obj instanceof ij1) || (th = ((ij1) obj).a) == null) {
            ej1.a(e, this, f, obj);
            return true;
        }
        v44Var.b(th);
        dj1.a(e, this, f, c);
        return true;
    }

    public final boolean n(Object obj, oj0 oj0Var, CompletableFuture$UniWhenComplete completableFuture$UniWhenComplete) {
        if (this.a == null) {
            Throwable th = null;
            if (completableFuture$UniWhenComplete != null) {
                try {
                    if (!completableFuture$UniWhenComplete.claim()) {
                        return false;
                    }
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
            }
            th = obj instanceof ij1 ? ((ij1) obj).a : null;
            opb opbVar = (opb) oj0Var;
            opbVar.getClass();
            Future future = (Future) opbVar.b;
            if (th == null && future != null && !future.isDone()) {
                future.cancel(false);
            }
            if (th == null) {
                ej1.a(e, this, f, obj);
                return true;
            }
            fj1.a(e, this, f, d(obj, th));
        }
        return true;
    }

    public final void o(CompletableFuture$UniCompletion completableFuture$UniCompletion) {
        while (!l(completableFuture$UniCompletion)) {
            if (this.a != null) {
                f(completableFuture$UniCompletion, null);
                break;
            }
        }
        if (this.a != null) {
            completableFuture$UniCompletion.tryFire(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    public final String toString() {
        String strK;
        Object obj = this.a;
        int i2 = 0;
        for (CompletableFuture$Completion completableFuture$Completion = this.b; completableFuture$Completion != null; completableFuture$Completion = completableFuture$Completion.next) {
            i2++;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (obj == null) {
            strK = i2 == 0 ? "[Not completed]" : ij6.k(i2, "[Not completed, ", " dependents]");
        } else if (obj instanceof ij1) {
            ij1 ij1Var = (ij1) obj;
            if (ij1Var.a != null) {
                strK = "[Completed exceptionally: " + ij1Var.a + "]";
            } else {
                strK = "[Completed normally]";
            }
        } else {
            strK = "[Completed normally]";
        }
        sb.append(strK);
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj = this.a;
        if (obj == null) {
            if (!Thread.interrupted()) {
                boolean zL = false;
                CompletableFuture$Signaller completableFuture$Signaller = null;
                while (true) {
                    Object obj2 = this.a;
                    if (obj2 != null) {
                        if (completableFuture$Signaller != null) {
                            completableFuture$Signaller.thread = null;
                            if (completableFuture$Signaller.interrupted) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        h();
                        obj = obj2;
                        break;
                    }
                    if (completableFuture$Signaller == null) {
                        CompletableFuture$Signaller completableFuture$Signaller2 = new CompletableFuture$Signaller(true, 0L, 0L);
                        if (Thread.currentThread() instanceof wi3) {
                            c.n(d, completableFuture$Signaller2);
                        }
                        completableFuture$Signaller = completableFuture$Signaller2;
                    } else if (!zL) {
                        zL = l(completableFuture$Signaller);
                    } else {
                        if (completableFuture$Signaller.interrupted) {
                            completableFuture$Signaller.thread = null;
                            a();
                            obj = null;
                            break;
                        }
                        try {
                            c.r(completableFuture$Signaller);
                        } catch (InterruptedException unused) {
                            completableFuture$Signaller.interrupted = true;
                        }
                    }
                }
            } else {
                obj = null;
                break;
            }
        }
        return j(obj);
    }
}
