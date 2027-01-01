package io.bidmachine.util.viewabilitytracker.checker;

import android.view.View;
import defpackage.abc;
import defpackage.b46;
import defpackage.d7a;
import defpackage.eb3;
import defpackage.j2a;
import defpackage.ki1;
import defpackage.m5;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ph6;
import defpackage.rv;
import defpackage.uq1;
import defpackage.vfb;
import defpackage.wfb;
import defpackage.yfb;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final yfb a;
    public final ph6 b;
    public final d7a c;
    public final Object d;
    public final AtomicBoolean e;
    public final AtomicInteger f;
    public final uq1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f3278h;

    public a(yfb yfbVar, ph6 ph6Var) {
        yfbVar.getClass();
        this.a = yfbVar;
        this.b = ph6Var;
        this.c = new d7a("ViewabilityChecker");
        this.d = new Object();
        this.e = new AtomicBoolean(false);
        this.f = new AtomicInteger(0);
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        this.g = abc.b(f.plus(j2aVarB, b46.a.e));
    }

    public final void a(eb3 eb3Var) {
        m5 m5Var = this.a.a;
        io.bidmachine.util.viewabilitytracker.a aVar = (io.bidmachine.util.viewabilitytracker.a) this.b.b;
        if (aVar.f3276h.contains(this)) {
            ((vfb) aVar.a.b).a.x(m5Var, eb3Var);
        }
    }

    public final void b() {
        m5 m5Var = this.a.a;
        io.bidmachine.util.viewabilitytracker.a aVar = (io.bidmachine.util.viewabilitytracker.a) this.b.b;
        CopyOnWriteArrayList copyOnWriteArrayList = aVar.f3276h;
        if (copyOnWriteArrayList.contains(this)) {
            copyOnWriteArrayList.remove(this);
            vfb vfbVar = (vfb) aVar.a.b;
            wfb wfbVar = vfbVar.a;
            wfbVar.y(m5Var);
            if (m5Var.b) {
                if (vfbVar.d.compareAndSet(false, true)) {
                    wfbVar.z();
                }
                vfbVar.b(true);
            }
        }
    }

    public final void c() {
        Long l = (Long) this.a.b.c;
        if (l == null || l.longValue() <= 0) {
            eb3 eb3Var = new eb3("Can't restart check - failureTimeoutMs must be greater than 0");
            io.bidmachine.util.log.a.d(this.c, eb3Var);
            a(eb3Var);
        } else {
            long jLongValue = l.longValue();
            this.f.set(0);
            uq1 uq1Var = this.g;
            c.d(uq1Var.a);
            pa2 pa2Var = ow2.a;
            ki1.C(uq1Var, b46.a.e, null, new ViewabilityCheckerImpl$scheduleCheck$1(jLongValue, this, null), 2);
        }
    }

    public final void d(final View view) {
        if (this.e.compareAndSet(false, true)) {
            synchronized (this.d) {
                this.c.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$start$1$1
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
                this.f3278h = new WeakReference(view);
                this.f.set(0);
                uq1 uq1Var = this.g;
                c.d(uq1Var.a);
                pa2 pa2Var = ow2.a;
                ki1.C(uq1Var, b46.a.e, null, new ViewabilityCheckerImpl$scheduleCheck$1(0L, this, null), 2);
                Unit unit = Unit.a;
            }
        }
    }

    public final void e() {
        synchronized (this.d) {
            try {
                this.e.set(false);
                WeakReference weakReference = this.f3278h;
                final View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    this.c.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$stop$1$1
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
                }
                c.d(this.g.a);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
