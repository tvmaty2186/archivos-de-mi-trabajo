package io.adjoe.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/ActivityTracker;", "", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function1;", "Landroid/app/Activity;", "", HandleInvocationsFromAdViewer.KEY_ACTION, "runWithActivity", "(Lkotlin/jvm/functions/Function1;)V", "setup", "()V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ActivityTracker {
    public final Application a;
    public final ArrayList b;
    public WeakReference c;

    public ActivityTracker(@NotNull Application application) {
        application.getClass();
        this.a = application;
        this.b = new ArrayList();
    }

    public static final void access$executePendingList(ActivityTracker activityTracker) {
        ArrayList arrayList = activityTracker.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            activityTracker.runWithActivity((Function1) obj);
        }
        activityTracker.b.clear();
    }

    public static final Activity access$getCurrentActivity(ActivityTracker activityTracker) {
        WeakReference weakReference = activityTracker.c;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final void runWithActivity(@NotNull Function1<? super Activity, Unit> action) {
        action.getClass();
        WeakReference weakReference = this.c;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity != null) {
            action.invoke(activity);
        } else {
            this.b.add(action);
        }
    }

    public final void setup() {
        this.a.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacksListener() { // from class: io.adjoe.utils.ActivityTracker.setup.1
            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
                activity.getClass();
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(@NotNull Activity activity) {
                activity.getClass();
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(@NotNull Activity activity) {
                activity.getClass();
                if (Intrinsics.b(ActivityTracker.access$getCurrentActivity(ActivityTracker.this), activity)) {
                    ActivityTracker.this.c = null;
                }
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(@NotNull Activity activity) {
                activity.getClass();
                ActivityTracker.this.c = new WeakReference(activity);
                ActivityTracker.access$executePendingList(ActivityTracker.this);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
                ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(@NotNull Activity activity) {
                activity.getClass();
            }

            @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(@NotNull Activity activity) {
                activity.getClass();
            }
        });
    }
}
