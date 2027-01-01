package io.bidmachine.util.viewabilitytracker;

import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.d7a;
import defpackage.dd1;
import defpackage.fq;
import defpackage.ph6;
import defpackage.si5;
import defpackage.yfb;
import defpackage.zr1;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final si5 a;
    public final d7a b;
    public final Object c;
    public final ArrayList d;
    public final zr1 e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f3276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f3277i;

    public a(fq fqVar, si5 si5Var) {
        fqVar.getClass();
        this.a = si5Var;
        this.b = new d7a("ViewabilityTracker");
        this.c = new Object();
        ArrayList arrayList = fqVar.a;
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(new io.bidmachine.util.viewabilitytracker.checker.a((yfb) obj, new ph6(this, 28)));
        }
        this.d = arrayList2;
        this.e = new zr1(this, 3);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.f3276h = new CopyOnWriteArrayList(arrayList2);
    }

    public final void a(final View view) {
        view.getClass();
        if (!this.f3276h.isEmpty() && this.f.compareAndSet(false, true)) {
            synchronized (this.c) {
                this.b.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.ViewabilityTrackerImpl$start$1$1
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
                this.f3277i = new WeakReference(view);
                zr1 zr1Var = this.e;
                zr1Var.getClass();
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(zr1Var);
                }
                Unit unit = Unit.a;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f.set(false);
                WeakReference weakReference = this.f3277i;
                final View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    this.b.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.ViewabilityTrackerImpl$stop$1$1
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
                    e.i(view, this.e);
                }
                ArrayList arrayList = this.d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((io.bidmachine.util.viewabilitytracker.checker.a) obj).e();
                }
                this.g.set(false);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
