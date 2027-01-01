package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.iab.mraid.MraidActivity;
import io.bidmachine.iab.mraid.MraidType;
import io.bidmachine.iab.mraid.d;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.internal.q;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cp6 extends sra {
    public final MraidType a;
    public d b;
    public q c;

    public cp6(MraidType mraidType) {
        mraidType.getClass();
        this.a = mraidType;
    }

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        tra traVar = (tra) oraVar;
        contextProvider.getClass();
        traVar.getClass();
        ((ura) praVar).getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        ip6 ip6Var = new ip6(ldVar);
        if (ip6Var.V(traVar)) {
            String strPrepareCreativeForMeasure = ip6Var.q;
            if (strPrepareCreativeForMeasure == null) {
                j2b.h("Required value was null.");
                return;
            }
            Context applicationContext = contextProvider.getApplicationContext();
            applicationContext.getClass();
            if (ip6Var.u) {
                q qVar = new q();
                this.c = qVar;
                strPrepareCreativeForMeasure = qVar.prepareCreativeForMeasure(strPrepareCreativeForMeasure);
                strPrepareCreativeForMeasure.getClass();
            }
            fra.a(new vc(this, ip6Var, applicationContext, traVar, strPrepareCreativeForMeasure, 5));
        }
    }

    @Override // defpackage.nra
    public final void c() {
        q qVar = this.c;
        if (qVar != null) {
            qVar.destroy(new zo6(this, 1));
            this.c = null;
            return;
        }
        try {
            d dVar = this.b;
            if (dVar != null) {
                dVar.d();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sra
    public final void f(ContextProvider contextProvider, tra traVar, RendererConfiguration rendererConfiguration) {
        contextProvider.getClass();
        traVar.getClass();
        d dVar = this.b;
        if (dVar == null) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("MRAID fullscreen object is null"));
            return;
        }
        if (!dVar.g || dVar.e == null) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("MRAID fullscreen object is not ready"));
            return;
        }
        if (dVar.b.get()) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("MRAID fullscreen object is already was shown"));
            return;
        }
        Context context = contextProvider.getContext();
        SparseArray sparseArray = MraidActivity.e;
        int i2 = dVar.a;
        if (context == null) {
            e.c("MraidActivity", "Context is null during showing MraidActivity", new Object[0]);
            dVar.c(new yq4(2, "Context is null during showing MraidActivity"));
            return;
        }
        MraidType mraidType = this.a;
        if (mraidType == null) {
            e.c("MraidActivity", "MraidType is null during showing MraidActivity", new Object[0]);
            dVar.c(new yq4(2, "MraidType is null during showing MraidActivity"));
            return;
        }
        try {
            MraidActivity.e.put(i2, dVar);
            Intent intentB = f94.b(context, MraidActivity.class);
            intentB.putExtra("InterstitialId", i2);
            intentB.putExtra("InterstitialType", mraidType);
            context.startActivity(intentB);
        } catch (Throwable th) {
            yl ylVar = new yl(th, 1);
            fp6 fp6Var = e.a;
            fp6Var.getClass();
            l92.f(fp6Var, 6, "MraidActivity", ylVar, null, 8);
            dVar.c(yq4.b("Exception during showing MraidActivity", th));
            MraidActivity.e.remove(i2);
        }
    }
}
