package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.f;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jyb extends l45 {
    public final AdSize k;
    public AdManagerAdView l;

    public jyb(q80 q80Var, f8a f8aVar, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, gb6 gb6Var, AdSize adSize) {
        super(q80Var, f8aVar, adsFormat, adUnit, gb6Var);
        this.k = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void b() {
        AdManagerAdView adManagerAdView = this.l;
        if (adManagerAdView != null) {
            adManagerAdView.setOnPaidEventListener(null);
            this.l.destroy();
            this.l = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void d(Context context, f fVar) {
        AdManagerAdView adManagerAdView = new AdManagerAdView(context);
        this.l = adManagerAdView;
        adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AdManagerAdView adManagerAdView2 = this.l;
        Waterfall.Configuration.AdUnit adUnit = this.d;
        adManagerAdView2.setAdUnitId(adUnit.getAdUnitId());
        this.l.setAdListener(new cv6(3, this, fVar));
        this.l.setOnPaidEventListener(new cyb(this));
        this.l.setAdSize(this.k);
        this.l.loadAd(g3c.a(adUnit));
    }

    @Override // defpackage.l45
    public final AdManagerAdView i() {
        return this.l;
    }
}
