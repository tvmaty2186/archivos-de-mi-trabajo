package com.crazymaple.im.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.crazymaple.im.client.ClientLogger;
import defpackage.ij6;
import defpackage.js1;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001&B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0011\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/crazymaple/im/core/ActivityLifecycleAppStateTracker;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/crazymaple/im/core/RSIMAppStateCallback;", "callback", "Lcom/crazymaple/im/core/AppStateBackgroundScheduler;", "backgroundScheduler", "", "backgroundDelayMillis", "<init>", "(Lcom/crazymaple/im/core/RSIMAppStateCallback;Lcom/crazymaple/im/core/AppStateBackgroundScheduler;J)V", "Landroid/app/Activity;", "activity", "", "onActivityStarted", "(Landroid/app/Activity;)V", "", "(Ljava/lang/Object;)V", "onActivityStopped", "", "isChangingConfigurations", "(Ljava/lang/Object;Z)V", "onActivityResumed", "onActivityPaused", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "reset", "()V", "isAppForeground", "()Z", "", "reason", "initializeForeground", "(Ljava/lang/String;)V", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ActivityLifecycleAppStateTracker implements Application.ActivityLifecycleCallbacks {
    public final RSIMAppStateCallback a;
    public final AppStateBackgroundScheduler b;
    public final long c;
    public final Set d;
    public final Set e;
    public AppStateBackgroundTask f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f773h;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/core/ActivityLifecycleAppStateTracker$Companion;", "", "", "BACKGROUND_DELAY_MILLIS", "J", "", "TAG", "Ljava/lang/String;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new Companion(null);
    }

    public ActivityLifecycleAppStateTracker(@NotNull RSIMAppStateCallback rSIMAppStateCallback, @NotNull AppStateBackgroundScheduler appStateBackgroundScheduler, long j) {
        rSIMAppStateCallback.getClass();
        appStateBackgroundScheduler.getClass();
        this.a = rSIMAppStateCallback;
        this.b = appStateBackgroundScheduler;
        this.c = j;
        this.d = Collections.newSetFromMap(new IdentityHashMap());
        this.e = Collections.newSetFromMap(new IdentityHashMap());
    }

    public static final void access$dispatchBackground(ActivityLifecycleAppStateTracker activityLifecycleAppStateTracker) {
        if (activityLifecycleAppStateTracker.f773h) {
            activityLifecycleAppStateTracker.d("dispatchBackground skipped because background already dispatched");
            return;
        }
        activityLifecycleAppStateTracker.d("dispatchBackground");
        activityLifecycleAppStateTracker.g = false;
        activityLifecycleAppStateTracker.f773h = true;
        activityLifecycleAppStateTracker.a.onAppBackground();
    }

    public final void a() {
        AppStateBackgroundTask appStateBackgroundTask = this.f;
        if (appStateBackgroundTask == null) {
            return;
        }
        appStateBackgroundTask.cancel();
        this.f = null;
        d("cancelPendingBackground");
    }

    public final void b() {
        if (this.g) {
            d("dispatchForeground skipped because already foreground");
            return;
        }
        this.g = true;
        this.f773h = false;
        d("dispatchForeground");
        this.a.onAppForeground();
    }

    public final void c(Object obj, String str, String str2) {
        StringBuilder sbS = ij6.s(str, " activity=");
        sbS.append(obj.getClass().getSimpleName() + '@' + System.identityHashCode(obj));
        sbS.append(' ');
        sbS.append(str2);
        d(sbS.toString());
    }

    public final void d(String str) {
        StringBuilder sbO = js1.o("ActivityLifecycleAppStateTracker ", str, ", isForeground=");
        sbO.append(this.g);
        sbO.append(", isBackgroundDispatched=");
        sbO.append(this.f773h);
        sbO.append(", started=");
        sbO.append(this.d.size());
        sbO.append(", resumed=");
        sbO.append(this.e.size());
        sbO.append(", hasPendingBackground=");
        sbO.append(this.f != null);
        ClientLogger.d("CMS_IM_LOG", sbO.toString());
    }

    public final void initializeForeground(@NotNull String reason) {
        reason.getClass();
        d("initializeForeground reason=" + reason);
        b();
    }

    /* JADX INFO: renamed from: isAppForeground, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        activity.getClass();
    }

    public final void onActivityPaused(@NotNull Object activity, boolean isChangingConfigurations) {
        activity.getClass();
        c(activity, "onActivityPaused", "before isChangingConfigurations=" + isChangingConfigurations);
        Set set = this.e;
        set.remove(activity);
        c(activity, "onActivityPaused", "after");
        if (isChangingConfigurations || !set.isEmpty()) {
            if (isChangingConfigurations) {
                d("onActivityPaused ignored background check because configuration is changing");
                return;
            } else {
                d("onActivityPaused ignored background check because resumedActivities is not empty");
                return;
            }
        }
        a();
        StringBuilder sb = new StringBuilder("scheduleBackgroundCheck delayMillis=");
        long j = this.c;
        sb.append(j);
        d(sb.toString());
        this.f = this.b.schedule(j, new Function0<Unit>() { // from class: com.crazymaple.im.core.ActivityLifecycleAppStateTracker$scheduleBackgroundCheck$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m347invoke() {
                this.this$0.f = null;
                this.this$0.d("backgroundCheck fired");
                boolean zIsEmpty = this.this$0.e.isEmpty();
                ActivityLifecycleAppStateTracker activityLifecycleAppStateTracker = this.this$0;
                if (zIsEmpty) {
                    ActivityLifecycleAppStateTracker.access$dispatchBackground(activityLifecycleAppStateTracker);
                } else {
                    activityLifecycleAppStateTracker.d("backgroundCheck ignored because resumedActivities is not empty");
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m347invoke();
                return Unit.a;
            }
        });
    }

    public final void onActivityResumed(@NotNull Object activity) {
        activity.getClass();
        c(activity, "onActivityResumed", "before");
        a();
        this.e.add(activity);
        Set set = this.d;
        if (set.isEmpty()) {
            set.add(activity);
            d("onActivityResumed recovered missing started activity");
        }
        c(activity, "onActivityResumed", "after");
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        activity.getClass();
        outState.getClass();
    }

    public final void onActivityStarted(@NotNull Object activity) {
        activity.getClass();
        c(activity, "onActivityStarted", "before");
        a();
        Set set = this.d;
        boolean zIsEmpty = set.isEmpty();
        set.add(activity);
        c(activity, "onActivityStarted", "after wasEmpty=" + zIsEmpty);
        if (zIsEmpty) {
            b();
        }
    }

    public final void onActivityStopped(@NotNull Object activity, boolean isChangingConfigurations) {
        activity.getClass();
        c(activity, "onActivityStopped", "before isChangingConfigurations=" + isChangingConfigurations);
        Set set = this.d;
        set.remove(activity);
        this.e.remove(activity);
        c(activity, "onActivityStopped", "after");
        if (isChangingConfigurations || !set.isEmpty()) {
            if (isChangingConfigurations) {
                d("onActivityStopped ignored background because configuration is changing");
                return;
            } else {
                d("onActivityStopped ignored background because startedActivities is not empty");
                return;
            }
        }
        a();
        if (this.f773h) {
            d("dispatchBackground skipped because background already dispatched");
            return;
        }
        d("dispatchBackground");
        this.g = false;
        this.f773h = true;
        this.a.onAppBackground();
    }

    public final void reset() {
        d("reset before");
        a();
        this.d.clear();
        this.e.clear();
        this.g = false;
        this.f773h = false;
        d("reset after");
    }

    public /* synthetic */ ActivityLifecycleAppStateTracker(RSIMAppStateCallback rSIMAppStateCallback, AppStateBackgroundScheduler appStateBackgroundScheduler, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(rSIMAppStateCallback, (i2 & 2) != 0 ? MainThreadAppStateBackgroundScheduler.INSTANCE : appStateBackgroundScheduler, (i2 & 4) != 0 ? 500L : j);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        activity.getClass();
        onActivityResumed((Object) activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        activity.getClass();
        onActivityStarted((Object) activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        activity.getClass();
        onActivityStopped(activity, activity.isChangingConfigurations());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        activity.getClass();
        onActivityPaused(activity, activity.isChangingConfigurations());
    }
}
