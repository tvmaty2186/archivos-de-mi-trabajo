package io.bidmachine.util.visibilitytracking;

import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.abc;
import defpackage.b46;
import defpackage.d7a;
import defpackage.du4;
import defpackage.j2a;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.uq1;
import io.bidmachine.util.e;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$Scope;
import io.bidmachine.util.viewabilitytracker.metric.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c {
    public final du4 a;
    public final d7a b;
    public final Object c;
    public final b d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final uq1 f3280i;
    public WeakReference j;

    public c(a aVar, du4 du4Var) {
        aVar.getClass();
        this.a = du4Var;
        this.b = new d7a("VisibilityTracker");
        this.c = new Object();
        this.d = new b(this);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        this.f3280i = abc.b(f.plus(j2aVarB, b46.a.e));
        ArrayList arrayList = new ArrayList();
        Float fValueOf = Float.valueOf(1.0f);
        arrayList.add(new io.bidmachine.util.viewabilitytracker.metric.a(true, fValueOf, fValueOf, fValueOf));
        arrayList.add(new d(ViewabilityVisibilityMetric$Scope.PARENT_VIEW, 50.0f));
        this.f3279h = arrayList;
    }

    public final void a(final View view) {
        view.getClass();
        if (this.e.compareAndSet(false, true)) {
            synchronized (this.c) {
                this.b.a(null, new Function0<String>() { // from class: io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$start$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Start tracking - " + view;
                    }
                });
                this.j = new WeakReference(view);
                b bVar = this.d;
                bVar.getClass();
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(bVar);
                }
                Unit unit = Unit.a;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.e.set(false);
                WeakReference weakReference = this.j;
                final View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    this.b.a(null, new Function0<String>() { // from class: io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$stop$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Stop tracking - " + view;
                        }
                    });
                    e.i(view, this.d);
                }
                kotlinx.coroutines.c.d(this.f3280i.a);
                this.f.set(false);
                this.g.set(false);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
