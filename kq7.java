package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kq7 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ oq7 a;

    public kq7(oq7 oq7Var) {
        this.a = oq7Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        activity.getClass();
        oq7 oq7Var = this.a;
        if (oq7Var.j || !oq7Var.e(null) || bq7.b || (activity instanceof EpisodePlayerActivity)) {
            return;
        }
        oq7Var.j = true;
        oq7Var.k = activity;
        activity.getWindow().getDecorView().post(new oi5(29, oq7Var, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        oq7 oq7Var = this.a;
        if (oq7Var.k == activity) {
            oq7Var.j = false;
            oq7Var.k = null;
        }
    }
}
