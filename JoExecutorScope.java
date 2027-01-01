package io.adjoe.executor;

import defpackage.do3;
import defpackage.j2b;
import defpackage.oc;
import defpackage.px8;
import defpackage.u44;
import defpackage.y02;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.utils.ThredingUtilsKt;
import io.adjoe.utils.Time;
import java.io.InterruptedIOException;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0001#J\u001f\u0010\u0006\u001a\u00020\u00032\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00032\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u000b\u0010\u0007J'\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\u00032\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\f\u0010\u0007J'\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\f\u0010\nJI\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u00132\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Lio/adjoe/executor/JoExecutorScope;", "", "Lkotlin/Function0;", "", "Lio/adjoe/utils/Task;", "task", "cpu", "(Lkotlin/jvm/functions/Function0;)V", "Lio/adjoe/utils/Time;", "delay", "(Lio/adjoe/utils/Time;Lkotlin/jvm/functions/Function0;)V", "io", "ui", "timeout", "", "cancelOnTimeout", "onTimeout", "ioWithTimeout", "(Lio/adjoe/utils/Time;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "R", "Lkotlin/Result;", "ioWithTimeoutBlocking-0E7RQCE", "(Lio/adjoe/utils/Time;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ioWithTimeoutBlocking", "shutdown", "()V", "Lio/adjoe/executor/JoExecutor;", "a", "Lio/adjoe/executor/JoExecutor;", "getCpu", "()Lio/adjoe/executor/JoExecutor;", "b", "getIo", "c", "getUi", "Companion", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoExecutorScope {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JoExecutor cpu;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JoExecutor io;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JoExecutor ui;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/executor/JoExecutorScope$Companion;", "", "", "name", "", "ioThreadsCount", "Lkotlin/Function3;", "Lio/adjoe/executor/JoExecutor$Type;", "", "", "Lio/adjoe/executor/ExecutionErrorListener;", "onError", "Lio/adjoe/executor/JoExecutorScope;", "create", "(Ljava/lang/String;ILu44;)Lio/adjoe/executor/JoExecutorScope;", "joexecutor_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ JoExecutorScope create$default(Companion companion, String str, int i2, u44 u44Var, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = Math.max(2, Runtime.getRuntime().availableProcessors());
            }
            return companion.create(str, i2, u44Var);
        }

        public final JoExecutorScope create(String name, int ioThreadsCount, u44 onError) {
            name.getClass();
            onError.getClass();
            ThreadFactory threadFactoryA = s.a(name + "-cpu");
            ThreadFactory threadFactoryA2 = s.a(name + "-io");
            String strI = do3.i(name, "-ui");
            JoExecutor joExecutor = new JoExecutor(j.a, 1, onError);
            joExecutor.setThreadFactory(threadFactoryA);
            JoExecutor joExecutor2 = new JoExecutor(l.a, ioThreadsCount, onError);
            joExecutor2.setThreadFactory(threadFactoryA2);
            return new JoExecutorScope(joExecutor, joExecutor2, new q(new n(onError, strI)), null);
        }
    }

    public JoExecutorScope(JoExecutor joExecutor, JoExecutor joExecutor2, JoExecutor joExecutor3, DefaultConstructorMarker defaultConstructorMarker) {
        this.cpu = joExecutor;
        this.io = joExecutor2;
        this.ui = joExecutor3;
    }

    public static final void a(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    public static final void b(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    public static final void c(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    public static final Object d(Function0 function0) {
        function0.getClass();
        try {
            return function0.invoke();
        } catch (InterruptedIOException e) {
            Thread.currentThread().interrupt();
            CancellationException cancellationException = new CancellationException("Interrupted I/O");
            cancellationException.initCause(e);
            throw cancellationException;
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            CancellationException cancellationException2 = new CancellationException("Interrupted");
            cancellationException2.initCause(e2);
            throw cancellationException2;
        }
    }

    public static final Object e(Function0 function0) {
        function0.getClass();
        return function0.invoke();
    }

    public static final void f(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ioWithTimeout$default(JoExecutorScope joExecutorScope, Time time, boolean z, Function0 function0, Function0 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        joExecutorScope.ioWithTimeout(time, z, function0, function1);
    }

    /* JADX INFO: renamed from: ioWithTimeoutBlocking-0E7RQCE$default, reason: not valid java name */
    public static /* synthetic */ Object m663ioWithTimeoutBlocking0E7RQCE$default(JoExecutorScope joExecutorScope, Time time, boolean z, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return joExecutorScope.m664ioWithTimeoutBlocking0E7RQCE(time, z, function0);
    }

    public final void cpu(Function0<Unit> task) {
        task.getClass();
        this.cpu.execute(new oc(21, task));
    }

    public final JoExecutor getCpu() {
        return this.cpu;
    }

    public final JoExecutor getIo() {
        return this.io;
    }

    public final JoExecutor getUi() {
        return this.ui;
    }

    public final void io(Function0<Unit> task) {
        task.getClass();
        this.io.execute(new oc(20, task));
    }

    public final void ioWithTimeout(Time timeout, boolean cancelOnTimeout, Function0<Unit> onTimeout, Function0<Unit> task) {
        timeout.getClass();
        task.getClass();
        p pVar = new p(task);
        JoExecutor joExecutor = this.io;
        if (cancelOnTimeout) {
            task = pVar;
        }
        this.cpu.schedule(timeout, new o(joExecutor.submit(new oc(19, task)), cancelOnTimeout, onTimeout));
    }

    /* JADX INFO: renamed from: ioWithTimeoutBlocking-0E7RQCE, reason: not valid java name */
    public final <R> Object m664ioWithTimeoutBlocking0E7RQCE(Time timeout, boolean cancelOnTimeout, final Function0<? extends R> task) {
        Callable callable;
        timeout.getClass();
        task.getClass();
        if (ThredingUtilsKt.isMainThread()) {
            j2b.h("ioWithTimeoutBlocking must not be called from the UI thread");
            return null;
        }
        final int i2 = 1;
        if (cancelOnTimeout) {
            final int i3 = 0;
            callable = new Callable() { // from class: wh5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i4 = i3;
                    Function0 function0 = task;
                    switch (i4) {
                        case 0:
                            return JoExecutorScope.d(function0);
                        default:
                            return JoExecutorScope.e(function0);
                    }
                }
            };
        } else {
            callable = new Callable() { // from class: wh5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i4 = i2;
                    Function0 function0 = task;
                    switch (i4) {
                        case 0:
                            return JoExecutorScope.d(function0);
                        default:
                            return JoExecutorScope.e(function0);
                    }
                }
            };
        }
        try {
            Future futureSubmit = this.io.submit(callable);
            try {
                px8 px8Var = Result.Companion;
                return Result.m806constructorimpl(futureSubmit.get(timeout.toMillis(), TimeUnit.MILLISECONDS));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                px8 px8Var2 = Result.Companion;
                return Result.m806constructorimpl(new Result.Failure(e));
            } catch (CancellationException e2) {
                px8 px8Var3 = Result.Companion;
                return Result.m806constructorimpl(new Result.Failure(e2));
            } catch (ExecutionException e3) {
                e = e3;
                px8 px8Var4 = Result.Companion;
                Throwable cause = e.getCause();
                if (cause != null) {
                    e = cause;
                }
                return y02.h(e);
            } catch (TimeoutException e4) {
                if (cancelOnTimeout) {
                    futureSubmit.cancel(true);
                }
                px8 px8Var5 = Result.Companion;
                return Result.m806constructorimpl(new Result.Failure(e4));
            }
        } catch (RejectedExecutionException e5) {
            px8 px8Var6 = Result.Companion;
            return Result.m806constructorimpl(new Result.Failure(e5));
        }
    }

    public final void shutdown() {
        this.cpu.shutdown();
        this.io.shutdown();
        this.ui.shutdown();
    }

    public final void ui(Function0<Unit> task) {
        task.getClass();
        this.ui.execute(new oc(18, task));
    }

    public final void cpu(Time delay, Function0<Unit> task) {
        delay.getClass();
        task.getClass();
        this.cpu.schedule(delay, task);
    }

    public final void io(Time delay, Function0<Unit> task) {
        delay.getClass();
        task.getClass();
        this.io.schedule(delay, task);
    }

    public final void ui(Time delay, Function0<Unit> task) {
        delay.getClass();
        task.getClass();
        this.ui.schedule(delay, task);
    }
}
