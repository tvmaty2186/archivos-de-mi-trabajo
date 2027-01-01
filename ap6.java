package defpackage;

import android.content.Context;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.internal.q;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ap6 extends qra {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public MraidView b;
    public q c;

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        ora oraVar2 = (rra) oraVar;
        contextProvider.getClass();
        oraVar2.getClass();
        ((mc0) praVar).getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        ip6 ip6Var = new ip6(ldVar);
        if (ip6Var.V(oraVar2)) {
            String strPrepareCreativeForMeasure = ip6Var.q;
            if (strPrepareCreativeForMeasure == null) {
                j2b.h("Required value was null.");
                return;
            }
            VisibilitySource visibilitySource = ip6Var.v == CacheControl.FullLoad ? VisibilitySource.BidMachine : VisibilitySource.All;
            visibilitySource.getClass();
            ((AdProcessCallback) ((ve) oraVar2).b).setVisibilitySource(visibilitySource);
            Context applicationContext = contextProvider.getApplicationContext();
            applicationContext.getClass();
            if (ip6Var.u) {
                q qVar = new q(true);
                this.c = qVar;
                strPrepareCreativeForMeasure = qVar.prepareCreativeForMeasure(strPrepareCreativeForMeasure);
                strPrepareCreativeForMeasure.getClass();
            }
            fra.a(new vc(ip6Var, oraVar2, this, applicationContext, strPrepareCreativeForMeasure, 4));
        }
    }

    @Override // defpackage.nra
    public final void c() {
        q qVar = this.c;
        if (qVar != null) {
            qVar.destroy(new zo6(this, 0));
            this.c = null;
            return;
        }
        try {
            MraidView mraidView = this.b;
            if (mraidView != null) {
                mraidView.l();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
        this.b = null;
    }

    @Override // defpackage.nra
    public final void d() {
        q qVar = this.c;
        if (qVar != null) {
            qVar.c();
        }
    }

    @Override // defpackage.nra
    public final void e(boolean z) {
        fra.a(new i30(this, z, 5));
    }

    @Override // defpackage.wra
    public final void f(RendererConfiguration rendererConfiguration) {
        MraidView mraidView;
        if (this.a.compareAndSet(false, true) && (mraidView = this.b) != null) {
            mraidView.r(null);
        }
    }
}
