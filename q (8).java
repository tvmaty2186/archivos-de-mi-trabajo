package io.adjoe.executor;

import android.os.Handler;
import android.os.Looper;
import defpackage.d5c;
import io.adjoe.utils.Time;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q extends JoExecutor {
    public final Handler c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n nVar) {
        super(m.a, 0, nVar, 2, null);
        nVar.getClass();
        this.c = new Handler(Looper.getMainLooper());
    }

    public static final void a(Runnable runnable, q qVar) {
        runnable.getClass();
        qVar.getClass();
        try {
            runnable.run();
        } catch (Throwable th) {
            qVar.a.invoke(th);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.c.post(new d5c(16, runnable, this));
    }

    @Override // io.adjoe.executor.AbstractC3006r
    public final void schedule(Time time, Function0 function0) {
        time.getClass();
        function0.getClass();
        this.c.postDelayed(new d5c(17, function0, this), time.toMillis());
    }

    public static final void a(Function0 function0, q qVar) {
        function0.getClass();
        qVar.getClass();
        try {
            function0.invoke();
        } catch (Throwable th) {
            qVar.a.invoke(th);
        }
    }
}
