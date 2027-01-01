package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.rendering.ad.fullscreen.FullScreenActivity;
import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pf extends sra {
    public c44 a;

    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        ora oraVar2 = (tra) oraVar;
        contextProvider.getClass();
        oraVar2.getClass();
        ((ura) praVar).getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        Context applicationContext = contextProvider.getApplicationContext();
        applicationContext.getClass();
        nd ndVar = new tf(ldVar, oraVar2).q;
        if (ndVar == null) {
            ((AdProcessCallback) ((ve) oraVar2).b).processLoadFail(eb0.d("rendering_configuration"));
            return;
        }
        if (ndVar == null) {
            j2b.h("Required value was null.");
            return;
        }
        c44 c44Var = new c44(applicationContext, ndVar);
        oraVar2.getClass();
        pz pzVar = new pz();
        pzVar.a = oraVar2;
        Context applicationContext2 = applicationContext.getApplicationContext();
        applicationContext2.getClass();
        pzVar.b = applicationContext2;
        c44Var.c = pzVar;
        this.a = c44Var;
        if (c44Var.a.b()) {
            ab6 ab6Var = new ab6(c44Var, 26);
            AdView adView = c44Var.b;
            adView.setAdViewListener(ab6Var);
            adView.h();
        }
    }

    @Override // defpackage.nra
    public final void c() {
        c44 c44Var = this.a;
        if (c44Var != null) {
            c44Var.a.f();
            c44Var.b.g();
        }
        this.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sra
    public final void f(ContextProvider contextProvider, tra traVar, RendererConfiguration rendererConfiguration) {
        contextProvider.getClass();
        traVar.getClass();
        c44 c44Var = this.a;
        if (c44Var == null) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("AdaptiveRendering fullscreen object is null"));
            return;
        }
        f2c f2cVar = c44Var.a;
        if (!f2cVar.e()) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("AdaptiveRendering fullscreen object not loaded"));
            return;
        }
        if (f2cVar.l.get()) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("AdaptiveRendering fullscreen object already is finished"));
            return;
        }
        if (rendererConfiguration != null) {
            Context applicationContext = contextProvider.getApplicationContext();
            applicationContext.getClass();
            Drawable watermarkDrawable = rendererConfiguration.getWatermarkDrawable(applicationContext);
            if (watermarkDrawable != null) {
                c44Var.b.setWatermark(watermarkDrawable);
            }
        }
        Context applicationContext2 = contextProvider.getApplicationContext();
        applicationContext2.getClass();
        int i2 = 0;
        if (!f2cVar.e()) {
            fra.a(new z34(c44Var, new eb3("FullScreenAd not loaded"), i2));
            return;
        }
        try {
            f94.f2748i = c44Var;
            applicationContext2.startActivity(f94.b(applicationContext2, FullScreenActivity.class));
        } catch (Throwable unused) {
            f94.f2748i = null;
            fra.a(new z34(c44Var, new eb3("Ad is null"), i2));
        }
    }
}
