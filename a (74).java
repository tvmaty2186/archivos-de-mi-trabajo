package io.bidmachine.rendering.internal.controller;

import defpackage.ao;
import defpackage.d3c;
import defpackage.df;
import defpackage.eb3;
import defpackage.f2c;
import defpackage.fra;
import defpackage.l4c;
import defpackage.mq5;
import defpackage.r3c;
import defpackage.ye;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.e;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements l4c, r3c {
    public final /* synthetic */ c a;

    public /* synthetic */ a(c cVar) {
        this.a = cVar;
    }

    @Override // defpackage.l4c
    public void a(d3c d3cVar) {
        d3cVar.getClass();
        c cVar = this.a;
        mq5.b(cVar.c, "onAdPhaseCommitVisible (%s)", false, d3cVar);
        cVar.g(d3cVar);
    }

    @Override // defpackage.l4c
    public void b(d dVar, eb3 eb3Var) {
        AdView adView;
        eb3Var.getClass();
        c cVar = this.a;
        io.bidmachine.util.c cVar2 = cVar.c;
        df dfVar = cVar.b;
        mq5.b(cVar2, "onAdPhaseFailToLoad (%s) - %s", true, dVar, eb3Var);
        mq5.b(cVar.c, "removeAndDestroyAdPhaseController (%s)", false, dVar);
        cVar.f.remove(dVar);
        cVar.d(dVar);
        f2c f2cVar = cVar.e;
        if (!f2cVar.e()) {
            if (f2cVar.c(false)) {
                dfVar.b(cVar, eb3Var);
                return;
            }
            return;
        }
        if (f2cVar.d.get()) {
            cVar.b(new eb3("Fail to load after show (CacheType - " + cVar.a.a + ") - " + eb3Var));
            return;
        }
        boolean zCompareAndSet = f2cVar.n.compareAndSet(false, true);
        if (zCompareAndSet) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expired);
        }
        if (zCompareAndSet && (adView = (AdView) dfVar.a.get()) != null) {
            io.bidmachine.rendering.internal.state.a aVar = adView.f;
            boolean zCompareAndSet2 = aVar.n.compareAndSet(false, true);
            if (zCompareAndSet2) {
                aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expired);
            }
            if (zCompareAndSet2) {
                mq5.b(adView.b, "notifyAdExpired", false, new Object[0]);
                fra.a(new ye(adView, 2));
            }
        }
    }

    @Override // defpackage.l4c
    public void c(d3c d3cVar, eb3 eb3Var) {
        d3cVar.getClass();
        eb3Var.getClass();
        c cVar = this.a;
        mq5.b(cVar.c, "onAdPhaseCommitVisibleFailed (%s) - %s", true, d3cVar, eb3Var);
        if (cVar.e.g()) {
            AdView adView = (AdView) cVar.b.a.get();
            if (adView != null) {
                adView.j(eb3Var);
            }
            d3c d3cVar2 = cVar.m;
            Function0 function0A = e.a(new b.e(d3cVar2, cVar, null));
            if (d3cVar2 == null) {
                function0A.invoke();
            } else {
                cVar.k.f(((d) d3cVar2).v().c, null, function0A);
            }
        }
    }

    @Override // defpackage.l4c
    public void d(d dVar) {
        c cVar = this.a;
        mq5.b(cVar.c, "onAdPhaseLoaded (%s)", false, dVar);
        ConcurrentLinkedQueue concurrentLinkedQueue = cVar.f;
        if (concurrentLinkedQueue == null || !concurrentLinkedQueue.isEmpty()) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                if (!((d) ((d3c) it.next())).c.e()) {
                    return;
                }
            }
        }
        cVar.c(null);
        if (cVar.e.c(true)) {
            cVar.b.a(cVar);
        }
    }

    public void e(ao aoVar, Function0 function0) {
        c cVar = this.a;
        cVar.k.f(cVar.l, aoVar, new b.g(cVar, function0));
    }
}
