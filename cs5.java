package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cs5 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final WeakHashMap f2568i = new WeakHashMap();
    public final Application a;
    public long f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f2569h;
    public final Set b = Collections.newSetFromMap(new WeakHashMap());
    public WeakReference c = new WeakReference(null);
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public volatile as5 g = new as5(false, 0, "", SystemClock.elapsedRealtime(), 0, 0);

    public cs5(Application application) {
        this.a = application;
    }

    public final void a(Function1 function1) {
        function1.getClass();
        Triple triple = (Triple) e(new r55(9, this, function1));
        ((bs5) triple.getFirst()).a(((Number) triple.getSecond()).longValue(), (as5) triple.getThird());
    }

    public final synchronized void b(Function1 function1) {
        function1.getClass();
        hd1.w(new zr5(0, function1), this.e);
        c();
    }

    public final void c() {
        if (this.f2569h && this.d.isEmpty() && this.e.isEmpty()) {
            this.a.unregisterActivityLifecycleCallbacks(this);
            this.f2569h = false;
            this.b.clear();
            this.c = new WeakReference(null);
        }
    }

    public final void d(Activity activity, boolean z, boolean z2) {
        synchronized (this) {
            Set set = this.b;
            try {
                if (z) {
                    set.add(activity);
                } else {
                    set.remove(activity);
                }
                if (!z && activity.isChangingConfigurations() && this.b.isEmpty()) {
                    return;
                }
                as5 as5Var = this.g;
                Set set2 = this.b;
                set2.getClass();
                int i2 = 1;
                boolean z3 = !set2.isEmpty();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - as5Var.d;
                if (j < 0) {
                    j = 0;
                }
                long j2 = as5Var.b;
                if (z3 == as5Var.a) {
                    i2 = 0;
                }
                long j3 = j2 + ((long) i2);
                String name = z2 ? activity.getClass().getName() : as5Var.c;
                long j4 = as5Var.e;
                boolean z4 = as5Var.a;
                this.g = new as5(z3, j3, name, jElapsedRealtime, j4 + (z4 ? j : 0L), as5Var.f + (!z4 ? j : 0L));
                long j5 = this.f + 1;
                this.f = j5;
                Triple triple = new Triple(Long.valueOf(j5), this.g, CollectionsKt.q0(this.e));
                Iterator it = ((Iterable) triple.getThird()).iterator();
                while (it.hasNext()) {
                    ((bs5) it.next()).a(((Number) triple.getFirst()).longValue(), (as5) triple.getSecond());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object e(Function0 function0) {
        Object objH;
        Boolean bool;
        while (true) {
            if (this.f2569h) {
                bool = null;
            } else {
                try {
                    px8 px8Var = Result.Companion;
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    objH = Result.m806constructorimpl(Boolean.valueOf(runningAppProcessInfo.importance <= 100));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool2;
                }
                bool = (Boolean) objH;
                bool.getClass();
            }
            synchronized (this) {
                try {
                    if (this.f2569h) {
                        break;
                    }
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        as5 as5Var = this.g;
                        this.g = as5.a(as5Var, zBooleanValue, as5Var.b + ((long) (as5Var.a != zBooleanValue ? 1 : 0)), null, SystemClock.elapsedRealtime(), 52);
                        this.f++;
                        this.a.registerActivityLifecycleCallbacks(this);
                        this.f2569h = true;
                        break;
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return function0.invoke();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                Unit unit = Unit.a;
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        d(activity, false, false);
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivityDestroyed(activity);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        if (this.c.get() == activity) {
            this.c = new WeakReference(null);
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivityPaused(activity);
                Unit unit = Unit.a;
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        synchronized (this) {
            if (this.f2569h) {
                this.c = new WeakReference(activity);
                Unit unit = Unit.a;
                d(activity, true, true);
                for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
                    try {
                        px8 px8Var = Result.Companion;
                        activityLifecycleCallbacks.getClass();
                        activityLifecycleCallbacks.onActivityResumed(activity);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                Unit unit = Unit.a;
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        d(activity, true, false);
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivityStarted(activity);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        d(activity, false, false);
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.d) {
            try {
                px8 px8Var = Result.Companion;
                activityLifecycleCallbacks.getClass();
                activityLifecycleCallbacks.onActivityStopped(activity);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }
}
