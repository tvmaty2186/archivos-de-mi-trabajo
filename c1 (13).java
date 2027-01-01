package com.vungle.ads.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import defpackage.d7b;
import defpackage.mb;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c1 {
    public final Map a;
    public final Handler b;
    public final Rect c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public WeakReference e;
    public final b1 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2506h;

    public c1(Context context, WeakHashMap weakHashMap, Handler handler) {
        context.getClass();
        weakHashMap.getClass();
        handler.getClass();
        this.a = weakHashMap;
        this.b = handler;
        this.c = new Rect();
        this.f = new b1(this);
        this.d = new mb(this, 2);
        this.e = new WeakReference(null);
        this.f2506h = a(context, (View) null);
    }

    public static final void d(c1 c1Var) {
        if (c1Var.g) {
            return;
        }
        c1Var.g = true;
        c1Var.b.postDelayed(c1Var.f, 100L);
    }

    public final boolean a(Context context, View view) {
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.e.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            return true;
        }
        View viewFindViewById = null;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && (decorView = window.getDecorView()) != null) {
            viewFindViewById = decorView.findViewById(R.id.content);
        }
        if (viewFindViewById == null && view != null) {
            WeakHashMap weakHashMap = d7b.a;
            if (!view.isAttachedToWindow()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("c1", "Trying to call View#rootView() on an unattached View.");
            }
            View rootView = view.getRootView();
            if (rootView != null) {
                viewFindViewById = rootView.findViewById(R.id.content);
            }
            if (viewFindViewById == null) {
                viewFindViewById = rootView;
            }
        }
        if (viewFindViewById == null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("c1", "Unable to set ViewTreeObserver due to no available root view.");
            return false;
        }
        ViewTreeObserver viewTreeObserver2 = viewFindViewById.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            this.e = new WeakReference(viewTreeObserver2);
            viewTreeObserver2.addOnPreDrawListener(this.d);
            return true;
        }
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("c1", "The root view tree observer was not alive");
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c1(Context context) {
        this(context, new WeakHashMap(10), new Handler(Looper.getMainLooper()));
        context.getClass();
    }

    public static final boolean a(c1 c1Var, View view, int i2) {
        c1Var.getClass();
        if (view != null && view.getVisibility() == 0 && view.getParent() != null) {
            ViewParent parent = view.getParent();
            while (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.getVisibility() != 0) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("ImpressionTracker", "Parent visibility is not visible: " + parent);
                    return false;
                }
                parent = viewGroup.getParent();
            }
            if (view.getGlobalVisibleRect(c1Var.c)) {
                long jHeight = ((long) c1Var.c.height()) * ((long) c1Var.c.width());
                long height = ((long) view.getHeight()) * ((long) view.getWidth());
                if (height > 0 && 100 * jHeight >= ((long) i2) * height) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(View view, z0 z0Var) {
        view.getClass();
        this.f2506h = a(view.getContext(), view);
        a1 a1Var = (a1) this.a.get(view);
        if (a1Var == null) {
            a1Var = new a1();
            this.a.put(view, a1Var);
            if (!this.g) {
                this.g = true;
                this.b.postDelayed(this.f, 100L);
            }
        }
        a1Var.c();
        a1Var.a(z0Var);
    }

    public final void a(View view) {
        view.getClass();
        this.a.remove(view);
    }

    public final void a() {
        this.a.clear();
        this.b.removeMessages(0);
        this.g = false;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.e.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.d);
        }
        this.e.clear();
    }

    public static final boolean a(c1 c1Var) {
        c1Var.getClass();
        if (!c1Var.g) {
            c1Var.g = true;
            c1Var.b.postDelayed(c1Var.f, 100L);
        }
        return true;
    }
}
