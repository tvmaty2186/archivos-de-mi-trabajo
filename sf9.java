package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import com.appsflyer.internal.n;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.internal.a;
import com.facebook.appevents.k;
import com.facebook.g;
import com.facebook.h;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.g1;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.google.firebase.sessions.i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class sf9 implements Application.ActivityLifecycleCallbacks {
    public static final sf9 b = new sf9(0);
    public static boolean c;
    public static i d;
    public final /* synthetic */ int a;

    public /* synthetic */ sf9(int i2) {
        this.a = i2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityCreated");
                j8.b.execute(new s(2));
                break;
            case 2:
                activity.getClass();
                break;
            default:
                py5.b(activity);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityDestroyed");
                hc1 hc1Var = hc1.a;
                Set set = st1.a;
                if (!set.contains(hc1.class)) {
                    try {
                        kc1 kc1VarJ = kc1.f.j();
                        if (!set.contains(kc1VarJ)) {
                            try {
                                ((HashMap) kc1VarJ.a).remove(Integer.valueOf(activity.hashCode()));
                            } catch (Throwable th) {
                                st1.a(kc1VarJ, th);
                                return;
                            }
                            break;
                        }
                    } catch (Throwable th2) {
                        st1.a(hc1.class, th2);
                        return;
                    }
                }
                break;
            case 2:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                i iVar = d;
                if (iVar != null) {
                    iVar.b(2);
                }
                break;
            case 1:
                activity.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityPaused");
                AtomicInteger atomicInteger = j8.f;
                int i2 = 0;
                if (atomicInteger.decrementAndGet() < 0) {
                    atomicInteger.set(0);
                }
                j8.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strL = g1.l(activity);
                hc1 hc1Var = hc1.a;
                if (!st1.a.contains(hc1.class)) {
                    try {
                        if (hc1.f.get()) {
                            kc1.f.j().f(activity);
                            o9b o9bVar = hc1.d;
                            if (o9bVar != null) {
                                o9bVar.d();
                            }
                            SensorManager sensorManager = hc1.c;
                            if (sensorManager != null) {
                                sensorManager.unregisterListener(hc1.b);
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        st1.a(hc1.class, th);
                    }
                }
                j8.b.execute(new i8(jCurrentTimeMillis, strL, i2));
                break;
            case 2:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Unit unit;
        int i2 = 1;
        switch (this.a) {
            case 0:
                activity.getClass();
                i iVar = d;
                if (iVar != null) {
                    iVar.b(1);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    c = true;
                }
                break;
            case 1:
                activity.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityResumed");
                j8.l = new WeakReference(activity);
                j8.f.incrementAndGet();
                j8.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                j8.j = jCurrentTimeMillis;
                String strL = g1.l(activity);
                p9b p9bVar = hc1.b;
                hc1 hc1Var = hc1.a;
                Set set = st1.a;
                if (!set.contains(hc1.class)) {
                    try {
                        if (hc1.f.get()) {
                            kc1.f.j().a(activity);
                            Context applicationContext = activity.getApplicationContext();
                            String strB = j0.b();
                            a0 a0VarB = c0.b(strB);
                            if (a0VarB == null || !a0VarB.j) {
                                set.contains(hc1Var);
                            } else {
                                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                                if (sensorManager != null) {
                                    hc1.c = sensorManager;
                                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                    o9b o9bVar = new o9b(activity);
                                    hc1.d = o9bVar;
                                    j jVar = new j(14, (Object) a0VarB, strB);
                                    if (!set.contains(p9bVar)) {
                                        try {
                                            p9bVar.a = jVar;
                                        } catch (Throwable th) {
                                            st1.a(p9bVar, th);
                                        }
                                    }
                                    sensorManager.registerListener(p9bVar, defaultSensor, 2);
                                    if (a0VarB.j) {
                                        o9bVar.c();
                                    }
                                    break;
                                }
                            }
                            st1.a.contains(hc1Var);
                            break;
                        }
                    } catch (Throwable th2) {
                        st1.a(hc1.class, th2);
                    }
                }
                xj6 xj6Var = xj6.b;
                if (!st1.a.contains(xj6.class)) {
                    try {
                        if (xj6.c) {
                            CopyOnWriteArraySet copyOnWriteArraySet = fk6.d;
                            if (!new HashSet(fk6.a()).isEmpty()) {
                                HashMap map = hk6.e;
                                s62.E(activity);
                                break;
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th3) {
                        st1.a(xj6.class, th3);
                    }
                }
                f2a.d(activity);
                String str = j8.m;
                if (str != null && StringsKt.M(str, "ProxyBillingActivity", false) && !strL.equals("ProxyBillingActivity")) {
                    j8.c.execute(new s(i2));
                }
                j8.b.execute(new h8(activity.getApplicationContext(), strL, jCurrentTimeMillis));
                j8.m = strL;
                break;
            case 2:
                activity.getClass();
                a aVarU = a.b.u();
                if (aVarU != null) {
                    aVarU.b(activity);
                }
                break;
            default:
                py5.b(activity);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.a) {
            case 0:
                activity.getClass();
                bundle.getClass();
                break;
            case 1:
                activity.getClass();
                bundle.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivitySaveInstanceState");
                break;
            case 2:
                activity.getClass();
                bundle.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                j8.k++;
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityStarted");
                break;
            case 2:
                activity.getClass();
                a aVarU = a.b.u();
                if (aVarU != null) {
                    aVarU.b(activity);
                }
                break;
            default:
                py5.b(activity);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.a) {
            case 0:
                activity.getClass();
                break;
            case 1:
                activity.getClass();
                g gVar = t0.d;
                g.o(LoggingBehavior.APP_EVENTS, j8.a, "onActivityStopped");
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = k.c;
                h hVar = com.facebook.appevents.h.a;
                if (!st1.a.contains(com.facebook.appevents.h.class)) {
                    try {
                        com.facebook.appevents.h.b.execute(new n(3));
                    } catch (Throwable th) {
                        st1.a(com.facebook.appevents.h.class, th);
                    }
                }
                j8.k--;
                break;
            case 2:
                activity.getClass();
                break;
        }
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void c(Activity activity, Bundle bundle) {
    }
}
