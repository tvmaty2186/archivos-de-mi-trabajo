package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.utils.ActivityTracker;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z3 {
    public static volatile Context b;
    public static final z3 a = new z3();
    public static final Lazy c = kotlin.a.b(l2.a);
    public static final Lazy d = kotlin.a.b(g2.a);
    public static final Lazy e = kotlin.a.b(n3.a);
    public static final Lazy f = kotlin.a.b(z2.a);
    public static final Lazy g = kotlin.a.b(a3.a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f3069h = kotlin.a.b(x2.a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f3070i = kotlin.a.b(t3.a);
    public static final Lazy j = kotlin.a.b(m3.a);
    public static final Lazy k = kotlin.a.b(n2.a);
    public static final Lazy l = kotlin.a.b(w2.a);
    public static final Lazy m = kotlin.a.b(c3.a);
    public static final Lazy n = kotlin.a.b(e2.a);
    public static final Lazy o = kotlin.a.b(k2.a);
    public static final Lazy p = kotlin.a.b(c2.a);
    public static final Lazy q = kotlin.a.b(l3.a);
    public static final Lazy r = kotlin.a.b(y2.a);
    public static final Lazy s = kotlin.a.b(w3.a);
    public static final Lazy t = kotlin.a.b(v3.a);
    public static final Lazy u = kotlin.a.b(r2.a);
    public static final Lazy v = kotlin.a.b(m2.a);
    public static final Lazy w = kotlin.a.b(q2.a);
    public static final Lazy x = kotlin.a.b(d3.a);
    public static final Lazy y = kotlin.a.b(e3.a);
    public static final Lazy z = kotlin.a.b(v2.a);
    public static final Lazy A = kotlin.a.b(b3.a);
    public static final Lazy B = kotlin.a.b(i3.a);
    public static final Lazy C = kotlin.a.b(h3.a);
    public static final Lazy D = kotlin.a.b(g3.a);
    public static final Lazy E = kotlin.a.b(j3.a);
    public static final Lazy F = kotlin.a.b(k3.a);
    public static final Lazy G = kotlin.a.b(d2.a);
    public static final Lazy H = kotlin.a.b(j2.a);
    public static final Lazy I = kotlin.a.b(y3.a);
    public static final Lazy J = kotlin.a.b(h2.a);
    public static final Lazy K = kotlin.a.b(i2.a);
    public static final Lazy L = kotlin.a.b(p2.a);
    public static final Lazy M = kotlin.a.b(o2.a);
    public static final Lazy N = kotlin.a.b(p3.a);
    public static final Lazy O = kotlin.a.b(u3.a);
    public static final Lazy P = kotlin.a.b(r3.a);
    public static final Lazy Q = kotlin.a.b(s3.a);
    public static final Lazy R = kotlin.a.b(q3.a);
    public static final Lazy S = kotlin.a.b(o3.a);
    public static final Lazy T = kotlin.a.b(x3.a);
    public static final Lazy U = kotlin.a.b(u2.a);
    public static final Lazy V = kotlin.a.b(s2.a);
    public static final Lazy W = kotlin.a.b(t2.a);
    public static final Lazy X = kotlin.a.b(f3.a);
    public static final Lazy Y = kotlin.a.b(b2.a);
    public static final Lazy Z = kotlin.a.b(f2.a);

    public static final void a(Context context) {
        context.getClass();
        if (b != null) {
            return;
        }
        synchronized (a) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            b = applicationContext;
            ((ActivityTracker) d.getValue()).setup();
            ((rd) e.getValue()).a();
            Unit unit = Unit.a;
        }
    }

    public static c1 b() {
        Object value = c.getValue();
        value.getClass();
        return (c1) value;
    }

    public static final Context a() {
        Context context = b;
        if (context != null) {
            return context;
        }
        Intrinsics.h("appContext");
        throw null;
    }
}
