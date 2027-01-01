package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ads.networks.gam_dynamic.f;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n2c extends q45 {
    public AdManagerInterstitialAd k;

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void b() {
        AdManagerInterstitialAd adManagerInterstitialAd = this.k;
        if (adManagerInterstitialAd != null) {
            adManagerInterstitialAd.setFullScreenContentCallback(null);
            this.k.setOnPaidEventListener(null);
            this.k = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void d(Context context, f fVar) {
        Waterfall.Configuration.AdUnit adUnit = this.d;
        AdManagerInterstitialAd.load(context, adUnit.getAdUnitId(), h3c.a(adUnit), new w1c(this, fVar, 1));
    }

    @Override // defpackage.n45
    public final void i(Activity activity, u54 u54Var) {
        AdManagerInterstitialAd adManagerInterstitialAd = this.k;
        if (adManagerInterstitialAd != null) {
            adManagerInterstitialAd.setFullScreenContentCallback(new s0c(u54Var, 0));
            this.k.show(activity);
        } else {
            ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(eb0.c("Internal GAM interstitial object is null or not loaded"));
        }
    }
}
