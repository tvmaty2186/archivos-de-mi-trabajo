package defpackage;

import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.controller.d;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class q3c {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final /* synthetic */ d b;

    public q3c(d dVar) {
        this.b = dVar;
    }

    public void a(a aVar) {
        mq5.b(this.b.b, "AdElement (" + aVar + ") - onAdFormShown", false, new Object[0]);
    }

    public void b(a aVar, eb3 eb3Var) {
        aVar.getClass();
        eb3Var.getClass();
        d dVar = this.b;
        mq5.b(dVar.b, "AdElement (" + aVar + ") - onAdFormFailToLoad - " + eb3Var, true, new Object[0]);
        dVar.l.remove(aVar);
        if (aVar.l.get() && dVar.c.g()) {
            dVar.d.c(dVar, eb3Var);
        }
        g(aVar);
    }

    public final void c(a aVar) {
        aVar.getClass();
        if (this.a.compareAndSet(false, true)) {
            d dVar = this.b;
            mq5.b(dVar.b, "AdElement (" + aVar + ") - onAdFormLoaded", false, new Object[0]);
            dVar.l.remove(aVar);
            f(aVar);
        }
    }

    public final void d(a aVar, eb3 eb3Var) {
        mq5.b(this.b.b, "AdElement (" + aVar + ") - onAdFormFailToShow - " + eb3Var, true, new Object[0]);
    }

    public void e(a aVar, eb3 eb3Var) {
        mq5.b(this.b.b, "AdElement (" + aVar + ") - onAdFormExpired - " + eb3Var, true, new Object[0]);
        g(aVar);
    }

    public abstract void f(a aVar);

    public final void g(a aVar) {
        aVar.getClass();
        d dVar = this.b;
        dVar.m.remove(aVar);
        if (dVar.m.isEmpty() && dVar.c.g()) {
            dVar.d.a(dVar);
        }
    }
}
