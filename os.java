package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class os implements Application.ActivityLifecycleCallbacks {
    public static final fi4 r = new fi4(11);
    public static final WeakHashMap s = new WeakHashMap();
    public final Application a;
    public final cr d;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f3843i;
    public ViewTreeObserver j;
    public boolean k;
    public long l;
    public final cs5 q;
    public volatile ms b = new ms();
    public final Handler c = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final WeakHashMap f = new WeakHashMap();
    public final rv5 m = new rv5(this, 1);
    public final vk n = new vk(this, 1);
    public volatile WeakReference o = new WeakReference(null);
    public WeakReference p = new WeakReference(null);

    public os(Application application) {
        this.a = application;
        this.d = new cr(application);
        WeakHashMap weakHashMap = cs5.f2568i;
        this.q = l8c.t(application);
    }

    public static Fragment e(w wVar, Fragment fragment, int i2) {
        if (i2 >= 16 || wVar.J) {
            return null;
        }
        Fragment fragment2 = wVar.z;
        if (fragment2 != null && h(fragment2, fragment)) {
            w childFragmentManager = fragment2.getChildFragmentManager();
            childFragmentManager.getClass();
            Fragment fragmentE = e(childFragmentManager, fragment, i2 + 1);
            return fragmentE == null ? fragment2 : fragmentE;
        }
        List listF = wVar.c.f();
        listF.getClass();
        int size = listF.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return null;
            }
            Fragment fragment3 = (Fragment) listF.get(size);
            if (fragment3 != fragment2) {
                fragment3.getClass();
                if (h(fragment3, fragment)) {
                    w childFragmentManager2 = fragment3.getChildFragmentManager();
                    childFragmentManager2.getClass();
                    Fragment fragmentE2 = e(childFragmentManager2, fragment, i2 + 1);
                    return fragmentE2 == null ? fragment3 : fragmentE2;
                }
            }
        }
    }

    public static boolean h(Fragment fragment, Fragment fragment2) {
        View view;
        return fragment != fragment2 && fragment.isAdded() && fragment.isResumed() && !fragment.isHidden() && fragment.getUserVisibleHint() && (view = fragment.getView()) != null && view.isShown();
    }

    public final void a(Activity activity) {
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        WeakHashMap weakHashMap = this.f;
        if (weakHashMap.containsKey(fragmentActivity)) {
            return;
        }
        ns nsVar = new ns(this, 0);
        fragmentActivity.getSupportFragmentManager().U(nsVar, true);
        weakHashMap.put(fragmentActivity, nsVar);
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        this.c.removeCallbacks(this.m);
        this.k = false;
        ViewTreeObserver viewTreeObserver2 = this.j;
        vk vkVar = this.n;
        if (viewTreeObserver2 != null) {
            if (!viewTreeObserver2.isAlive()) {
                viewTreeObserver2 = null;
            }
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.removeOnGlobalLayoutListener(vkVar);
            }
        }
        View view = this.f3843i;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            if (!viewTreeObserver.isAlive() || viewTreeObserver == this.j) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(vkVar);
            }
        }
        this.j = null;
        this.f3843i = null;
    }

    public final void c(Function0 function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            this.c.post(new oc(6, function0));
        }
    }

    public final void d(Fragment fragment) {
        cr crVar = this.d;
        try {
            if (this.g == 0) {
                return;
            }
            try {
                Activity activity = (Activity) this.o.get();
                Fragment fragmentE = null;
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    activity = null;
                }
                if (activity == null) {
                    return;
                }
                FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
                if (fragmentActivity != null) {
                    w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    fragmentE = e(supportFragmentManager, fragment, 0);
                }
                Fragment fragment2 = (Fragment) this.p.get();
                String name = (fragmentE != null ? fragmentE.getClass() : activity.getClass()).getName();
                if (fragment2 == fragmentE && this.q.g.c.equals(name)) {
                    return;
                }
                this.p = new WeakReference(fragmentE);
                g(activity, fragmentE);
                f(name);
                if (crVar.a) {
                    xz8.G("screen.changed");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                }
            } catch (Throwable unused) {
                if (crVar.a) {
                    xz8.G("screen.failed");
                    Process.myPid();
                    SystemClock.elapsedRealtime();
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void f(String str) {
        cs5 cs5Var = this.q;
        cs5Var.getClass();
        synchronized (cs5Var) {
            if (cs5Var.g.c.equals(str)) {
                return;
            }
            cs5Var.g = as5.a(cs5Var.g, false, 0L, str, 0L, 59);
            long j = cs5Var.f + 1;
            cs5Var.f = j;
            Triple triple = new Triple(Long.valueOf(j), cs5Var.g, CollectionsKt.q0(cs5Var.e));
            Iterator it = ((Iterable) triple.getThird()).iterator();
            while (it.hasNext()) {
                ((bs5) it.next()).a(((Number) triple.getFirst()).longValue(), (as5) triple.getSecond());
            }
        }
    }

    public final void g(Activity activity, Fragment fragment) {
        String name = activity.getClass().getName();
        String name2 = fragment != null ? fragment.getClass().getName() : null;
        if (name2 == null) {
            name2 = "";
        }
        ms msVar = new ms(name, name2);
        if (Intrinsics.b(this.b, msVar)) {
            return;
        }
        this.b = msVar;
        if (this.g > 0) {
            for (Function1 function1 : this.e) {
                try {
                    px8 px8Var = Result.Companion;
                    function1.invoke(msVar);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        o04 o04Var;
        activity.getClass();
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null && (o04Var = (o04) this.f.remove(fragmentActivity)) != null) {
            fragmentActivity.getSupportFragmentManager().h0(o04Var);
        }
        if (this.o.get() == activity) {
            onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        if (this.o.get() != activity) {
            return;
        }
        b();
        this.o = new WeakReference(null);
        this.p = new WeakReference(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        b();
        this.o = new WeakReference(activity);
        this.p = new WeakReference(null);
        f(activity.getClass().getName());
        a(activity);
        if (this.f3842h > 0) {
            b();
            View decorView = activity.getWindow().getDecorView();
            this.f3843i = decorView;
            ViewTreeObserver viewTreeObserver = decorView != null ? decorView.getViewTreeObserver() : null;
            this.j = viewTreeObserver;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(this.n);
            }
        }
        g(activity, null);
        if (this.d.a) {
            try {
                xz8.G("screen.activity");
                Process.myPid();
                SystemClock.elapsedRealtime();
            } catch (Throwable unused) {
            }
        }
        d(null);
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
    }
}
