package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.widget.FrameLayout;
import defpackage.ae;
import defpackage.af;
import defpackage.ao;
import defpackage.d3c;
import defpackage.df;
import defpackage.eb3;
import defpackage.f2c;
import defpackage.fra;
import defpackage.m5;
import defpackage.mq5;
import defpackage.nd;
import defpackage.ps0;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.e;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.rendering.model.Orientation;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c {
    public final nd a;
    public final df b;
    public final io.bidmachine.util.c c;
    public final Context d;
    public final f2c e;
    public final ConcurrentLinkedQueue f;
    public final CopyOnWriteArraySet g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f3235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3236i;
    public final AtomicBoolean j;
    public final io.bidmachine.rendering.internal.c k;
    public f l;
    public volatile d3c m;
    public volatile d3c n;
    public final Orientation o;

    public c(Context context, nd ndVar, df dfVar) {
        context.getClass();
        ndVar.getClass();
        this.a = ndVar;
        this.b = dfVar;
        io.bidmachine.util.c cVar = new io.bidmachine.util.c("AdController");
        this.c = cVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.d = applicationContext;
        this.e = new f2c(cVar.toString());
        this.f = new ConcurrentLinkedQueue();
        this.g = new CopyOnWriteArraySet();
        this.f3235h = new AtomicBoolean(false);
        this.f3236i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new io.bidmachine.rendering.internal.c();
        this.o = ndVar.f;
    }

    public final void a(ps0 ps0Var) {
        AdView adView;
        if (this.e.f.get() || (adView = (AdView) this.b.a.get()) == null || adView.f.f.get()) {
            return;
        }
        fra.a(new ae(1, adView, ps0Var));
    }

    public final void b(eb3 eb3Var) {
        AdView adView;
        if (eb3Var != null && (adView = (AdView) this.b.a.get()) != null) {
            mq5.b(adView.b, "onPreparingForShowFail - %s", true, eb3Var);
            adView.d(new eb3("No phase loaded"));
        }
        d3c d3cVar = this.m;
        Function0 function0A = e.a(new b.e(d3cVar, this, null));
        if (d3cVar == null) {
            function0A.invoke();
        } else {
            this.k.f(((d) d3cVar).v().c, null, function0A);
        }
    }

    public final void c(ao aoVar) {
        if (this.f3236i.compareAndSet(false, true)) {
            AdView adView = (AdView) this.b.a.get();
            if (adView != null) {
                mq5.b(adView.b, "onPreparingForShowStarted", false, new Object[0]);
            }
            this.n = this.m;
            d3c d3cVar = (d3c) this.f.peek();
            d3c d3cVar2 = this.n;
            if (d3cVar == null) {
                b(this.n == null ? new eb3("No ad phase to show") : null);
            } else {
                if (d3cVar2 != d3cVar) {
                    this.f.remove(d3cVar);
                    ((d) d3cVar).w = new b(this, this.b);
                    this.m = d3cVar;
                }
                AdView adView2 = (AdView) this.b.a.get();
                if (adView2 != null) {
                    mq5.b(adView2.b, "onPreparingForShowComplete", false, new Object[0]);
                    fra.a(new af(d3cVar, adView2));
                }
                f fVar = this.l;
                if (fVar != null && this.j.compareAndSet(true, false)) {
                    this.k.f(fVar, aoVar, new b.h(fVar, this));
                }
            }
            this.f3236i.set(false);
        }
    }

    public final void d(d3c d3cVar) {
        d3cVar.getClass();
        mq5.b(this.c, "destroyAdPhaseController (%s)", false, d3cVar);
        d dVar = (d) d3cVar;
        dVar.s();
        g(dVar);
        if (this.m == dVar) {
            this.m = null;
        }
        if (this.n == dVar) {
            this.n = null;
        }
    }

    public final boolean e() {
        int i2 = 0;
        mq5.b(this.c, "performShow", false, new Object[0]);
        f2c f2cVar = this.e;
        f2cVar.d.set(true);
        f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.ShowInitiated);
        d3c d3cVar = this.m;
        if (d3cVar != null) {
            if (this.e.f2732h.get()) {
                d dVar = (d) d3cVar;
                dVar.n();
                i(dVar);
            }
            return true;
        }
        f fVar = this.l;
        if (fVar != null && this.j.compareAndSet(false, true)) {
            AdView adView = (AdView) this.b.a.get();
            if (adView != null) {
                mq5.b(adView.b, "showPlaceholder (%s)", false, fVar);
                fra.a(new af(i2, adView, fVar));
            }
            fVar.b.n();
        }
        j();
        return false;
    }

    public final void f(ao aoVar, Function0 function0) {
        d3c d3cVar = this.m;
        if (d3cVar == null) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        d3c d3cVar2 = this.n;
        if (d3cVar2 != null) {
            this.k.c(((d) d3cVar2).v().c, aoVar, e.a(new b.f(d3cVar2, this)));
        }
        io.bidmachine.rendering.internal.c cVar = this.k;
        FrameLayout frameLayout = ((d) d3cVar).v().c;
        Function0 function0A = e.a(new b.i(this, d3cVar, function0));
        cVar.a(frameLayout);
        if (frameLayout == null || aoVar == null) {
            function0A.invoke();
        } else {
            cVar.b(frameLayout, true, true, aoVar, function0A);
        }
    }

    public final void g(d3c d3cVar) {
        d3cVar.getClass();
        this.g.remove(d3cVar);
        if (this.g.isEmpty() && this.e.g()) {
            d3c d3cVar2 = this.m;
            if (d3cVar2 != null) {
                ((d) d3cVar2).t();
            }
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((d) ((d3c) it.next())).t();
            }
            AdView adView = (AdView) this.b.a.get();
            if (adView != null) {
                CopyOnWriteArrayList<Pair> copyOnWriteArrayList = adView.l;
                if (adView.f.g()) {
                    mq5.b(adView.b, "notifyAdCommitVisible", false, new Object[0]);
                    for (Pair pair : copyOnWriteArrayList) {
                        adView.a((m5) pair.getFirst(), (eb3) pair.getSecond());
                    }
                    copyOnWriteArrayList.clear();
                }
            }
        }
    }

    public final void h(d3c d3cVar) {
        ((d) d3cVar).w();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((d) ((d3c) it.next())).w();
        }
    }

    public final void i(d3c d3cVar) {
        f2c f2cVar = this.e;
        if (f2cVar.f2732h.get()) {
            ((d) d3cVar).l(true);
        }
        if (f2cVar.f2733i.get()) {
            ((d) d3cVar).l(false);
        }
    }

    public final void j() {
        if (this.f3235h.compareAndSet(false, true)) {
            for (d3c d3cVar : this.f) {
                mq5.b(this.c, "loadAdPhase (%s)", false, d3cVar);
                ((d) d3cVar).m();
            }
        }
    }

    public final String toString() {
        return this.c.toString();
    }
}
