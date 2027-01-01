package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleObserver;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class u36 {
    public static WeakReference a;
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static MainActivity a() {
        MainActivity mainActivity;
        WeakReference weakReference = a;
        if (weakReference == null || (mainActivity = (MainActivity) weakReference.get()) == null || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
            return null;
        }
        return mainActivity;
    }

    public static boolean b(int i2) {
        MainActivity mainActivityA = a();
        if (mainActivityA == null) {
            return false;
        }
        if (!b.compareAndSet(false, true)) {
            return true;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "unknown";
        mainActivityA.runOnUiThread(new u11(i2, ref$ObjectRef, mainActivityA, 11));
        return true;
    }

    public static void c(ds5 ds5Var, RecyclerViewAtViewPager2 recyclerViewAtViewPager2) {
        ds5Var.getClass();
        recyclerViewAtViewPager2.getClass();
        d(ds5Var, recyclerViewAtViewPager2, new h63(18, recyclerViewAtViewPager2, new Ref$IntRef()));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, s36] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, t36] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, android.view.ViewTreeObserver] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static void d(final ds5 ds5Var, final View view, final h63 h63Var) {
        ?? r9;
        MainActivity mainActivityA = a();
        if (mainActivityA == null || !mainActivityA.I) {
            Lifecycle$State lifecycle$StateB = ds5Var.getLifecycle().b();
            Lifecycle$State lifecycle$State = Lifecycle$State.DESTROYED;
            if (lifecycle$StateB == lifecycle$State) {
                return;
            }
            if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler == null) {
                    return;
                }
                mainHandler.post(new bw4(ds5Var, 3, view, h63Var));
                return;
            }
            if (ds5Var.getLifecycle().b() == lifecycle$State) {
                return;
            }
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            ref$ObjectRef.element = new ViewTreeObserver.OnPreDrawListener() { // from class: s36
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    WeakReference weakReference = u36.a;
                    MainActivity mainActivityA2 = u36.a();
                    ds5 ds5Var2 = ds5Var;
                    View view2 = view;
                    Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef;
                    Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef2;
                    Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef3;
                    if ((mainActivityA2 != null && mainActivityA2.I) || ds5Var2.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                        u36.e(ref$ObjectRef4, ref$ObjectRef5, ref$ObjectRef6, view2, ds5Var2);
                    } else if (((Boolean) h63Var.invoke(view2)).booleanValue()) {
                        u36.e(ref$ObjectRef4, ref$ObjectRef5, ref$ObjectRef6, view2, ds5Var2);
                        u36.b(1);
                    }
                    return true;
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                r9 = viewTreeObserver;
                r9 = 0;
            }
            if (r9 == 0) {
                return;
            }
            ref$ObjectRef2.element = r9;
            ref$ObjectRef3.element = new t36(ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, view, ds5Var);
            qr5 lifecycle = ds5Var.getLifecycle();
            T t = ref$ObjectRef3.element;
            t.getClass();
            lifecycle.a((LifecycleObserver) t);
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) ref$ObjectRef.element;
            if (onPreDrawListener != null) {
                r9.addOnPreDrawListener(onPreDrawListener);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view, ds5 ds5Var) {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) ref$ObjectRef.element;
        if (onPreDrawListener != null) {
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) ref$ObjectRef2.element;
            if (viewTreeObserver == null) {
                viewTreeObserver = view.getViewTreeObserver();
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
            } else {
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver == null) {
                    viewTreeObserver = view.getViewTreeObserver();
                    if (!viewTreeObserver.isAlive()) {
                        viewTreeObserver = null;
                    }
                }
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
        }
        ref$ObjectRef.element = null;
        ref$ObjectRef2.element = null;
        e92 e92Var = (e92) ref$ObjectRef3.element;
        if (e92Var != null) {
            ds5Var.getLifecycle().c(e92Var);
        }
        ref$ObjectRef3.element = null;
    }
}
