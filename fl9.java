package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public interface fl9 {
    default void a(Activity activity) {
        activity.getClass();
    }

    default void onActivityCreated(Activity activity) {
        activity.getClass();
    }

    default void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    default void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    void onActivityResumed(Activity activity);

    default void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    default void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    default void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
