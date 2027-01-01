package io.adjoe.foundation;

import android.app.Activity;
import android.app.Application;
import defpackage.q7c;
import io.adjoe.executor.JoExecutor;
import io.adjoe.utils.Time;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y1 {
    public final JoExecutor a;
    public final Application b;
    public final int c;
    public final AtomicBoolean d;
    public Runnable e;
    public x1 f;

    public y1(Activity activity, JoExecutor joExecutor) {
        activity.getClass();
        joExecutor.getClass();
        this.a = joExecutor;
        this.b = activity.getApplication();
        this.c = System.identityHashCode(activity);
        this.d = new AtomicBoolean(false);
    }

    public final boolean a() {
        if (!this.d.compareAndSet(false, true)) {
            return false;
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            this.a.remove(runnable);
        }
        this.e = null;
        x1 x1Var = this.f;
        if (x1Var != null) {
            this.b.unregisterActivityLifecycleCallbacks(x1Var);
        }
        this.f = null;
        return true;
    }

    public static final void a(y1 y1Var, x1 x1Var) {
        y1Var.getClass();
        x1Var.getClass();
        y1Var.f = x1Var;
    }

    public final y1 a(Time time, L l) {
        time.getClass();
        l.getClass();
        x1 x1Var = new x1(this, time, l);
        this.a.execute(new q7c(7, this, x1Var));
        this.b.registerActivityLifecycleCallbacks(x1Var);
        return this;
    }
}
