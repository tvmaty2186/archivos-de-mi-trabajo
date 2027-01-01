package io.adjoe.core.net;

import android.app.Activity;
import android.os.Bundle;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.utils.ActivityLifecycleCallbacksListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements ActivityLifecycleCallbacksListener {
    public int a;
    public final /* synthetic */ g0 b;

    public f0(g0 g0Var) {
        this.b = g0Var;
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        ((JoExecutorScope) g9.a.getValue()).cpu(new d0(this, this.b));
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        ((JoExecutorScope) g9.a.getValue()).cpu(new e0(this, this.b));
    }
}
