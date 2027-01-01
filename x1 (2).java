package io.adjoe.foundation;

import android.app.Activity;
import android.os.Bundle;
import defpackage.d5c;
import defpackage.l7c;
import defpackage.p6c;
import io.adjoe.utils.ActivityLifecycleCallbacksListener;
import io.adjoe.utils.Time;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x1 implements ActivityLifecycleCallbacksListener {
    public final /* synthetic */ y1 a;
    public final /* synthetic */ Time b;
    public final /* synthetic */ L c;

    public x1(y1 y1Var, Time time, L l) {
        this.a = y1Var;
        this.b = time;
        this.c = l;
    }

    public static final void a(y1 y1Var) {
        y1Var.getClass();
        Runnable runnable = y1Var.e;
        if (runnable != null) {
            y1Var.a.remove(runnable);
        }
        y1Var.e = null;
    }

    public static final void b(y1 y1Var, Function0 function0) {
        y1Var.getClass();
        function0.getClass();
        if (y1Var.d.get()) {
            return;
        }
        y1Var.a();
        function0.invoke();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        int iIdentityHashCode = System.identityHashCode(activity);
        y1 y1Var = this.a;
        if (iIdentityHashCode != y1Var.c || y1Var.d.get() || activity.isChangingConfigurations()) {
            return;
        }
        y1 y1Var2 = this.a;
        y1Var2.a.execute(new l7c(y1Var2, this.c, 0));
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        int iIdentityHashCode = System.identityHashCode(activity);
        y1 y1Var = this.a;
        if (iIdentityHashCode != y1Var.c) {
            return;
        }
        y1Var.a.execute(new p6c(y1Var, 5));
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (this.a.d.get()) {
            return;
        }
        int iIdentityHashCode = System.identityHashCode(activity);
        y1 y1Var = this.a;
        if (iIdentityHashCode != y1Var.c) {
            return;
        }
        l7c l7cVar = new l7c(y1Var, this.c, 1);
        y1Var.a.execute(new d5c(29, y1Var, l7cVar));
        this.a.a.schedule(l7cVar, this.b.toMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    public static final void a(y1 y1Var, Runnable runnable) {
        y1Var.getClass();
        runnable.getClass();
        y1Var.e = runnable;
    }

    public static final void a(y1 y1Var, Function0 function0) {
        y1Var.getClass();
        function0.getClass();
        y1Var.a();
        function0.invoke();
    }
}
