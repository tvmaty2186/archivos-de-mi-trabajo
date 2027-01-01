package defpackage;

import android.app.Application;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.w;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j8 {
    public static final String a;
    public static final ScheduledExecutorService b;
    public static final ScheduledExecutorService c;
    public static volatile ScheduledFuture d;
    public static final Object e;
    public static final AtomicInteger f;
    public static volatile jf9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f3378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f3379i;
    public static long j;
    public static int k;
    public static WeakReference l;
    public static String m;

    static {
        String canonicalName = j8.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        a = canonicalName;
        b = Executors.newSingleThreadScheduledExecutor();
        c = Executors.newSingleThreadScheduledExecutor();
        e = new Object();
        f = new AtomicInteger(0);
        f3378h = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (e) {
            try {
                if (d != null && (scheduledFuture = d) != null) {
                    scheduledFuture.cancel(false);
                }
                d = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final UUID b() {
        jf9 jf9Var;
        if (g == null || (jf9Var = g) == null) {
            return null;
        }
        return jf9Var.c;
    }

    public static final void c(Application application, String str) {
        application.getClass();
        int i2 = 1;
        if (f3378h.compareAndSet(false, true)) {
            w.a(new a23(23), FeatureManager$Feature.CodelessEvents);
            f3379i = str;
            application.registerActivityLifecycleCallbacks(new sf9(i2));
        }
    }
}
