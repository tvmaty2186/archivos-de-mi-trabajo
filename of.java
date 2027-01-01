package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class of extends qra {
    public AdView a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        rra rraVar = (rra) oraVar;
        contextProvider.getClass();
        rraVar.getClass();
        ((mc0) praVar).getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        Context applicationContext = contextProvider.getApplicationContext();
        applicationContext.getClass();
        nd ndVar = new tf(ldVar, rraVar).q;
        if (ndVar == null) {
            ((AdProcessCallback) ((ve) rraVar).b).processLoadFail(eb0.d("rendering_configuration"));
        } else {
            if (ndVar == null) {
                j2b.h("Required value was null.");
                return;
            }
            AdView adView = new AdView(applicationContext, ndVar);
            adView.setAdViewListener(new wt9(rraVar));
            this.a = adView;
            adView.h();
        }
    }

    @Override // defpackage.nra
    public final void c() {
        AdView adView = this.a;
        if (adView != null) {
            adView.g();
        }
        this.a = null;
    }

    @Override // defpackage.wra
    public final void f(RendererConfiguration rendererConfiguration) {
        AdView adView = this.a;
        if (adView == null || rendererConfiguration == null) {
            return;
        }
        Context context = adView.getContext();
        context.getClass();
        Drawable watermarkDrawable = rendererConfiguration.getWatermarkDrawable(context);
        if (watermarkDrawable != null) {
            adView.setWatermark(watermarkDrawable);
        }
    }
}
