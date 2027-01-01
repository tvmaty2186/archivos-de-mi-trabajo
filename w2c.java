package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w2c extends p45 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AdManagerInterstitialAd f4444i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w2c(a64 a64Var, AdsFormat adsFormat, d64 d64Var, int i2) {
        super(a64Var, adsFormat, d64Var);
        this.f4443h = i2;
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void b() {
        switch (this.f4443h) {
            case 0:
                AdManagerInterstitialAd adManagerInterstitialAd = this.f4444i;
                if (adManagerInterstitialAd != null) {
                    adManagerInterstitialAd.setFullScreenContentCallback(null);
                    this.f4444i = null;
                }
                break;
            case 1:
                AdManagerInterstitialAd adManagerInterstitialAd2 = this.f4444i;
                if (adManagerInterstitialAd2 != null) {
                    adManagerInterstitialAd2.setFullScreenContentCallback(null);
                    this.f4444i = null;
                }
                break;
            default:
                AdManagerInterstitialAd adManagerInterstitialAd3 = this.f4444i;
                if (adManagerInterstitialAd3 != null) {
                    adManagerInterstitialAd3.setFullScreenContentCallback(null);
                    this.f4444i = null;
                }
                break;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void d(Context context, z54 z54Var) {
        int i2 = this.f4443h;
        a64 a64Var = this.b;
        d64 d64Var = this.d;
        switch (i2) {
            case 0:
                AdManagerInterstitialAd.load(context, d64Var.a, ezb.a(a64Var, d64Var), new w1c(this, z54Var, 5));
                break;
            case 1:
                AdManagerInterstitialAd.load(context, d64Var.a, fzb.a(a64Var, d64Var), new w1c(this, z54Var, 3));
                break;
            default:
                AdManagerInterstitialAd.load(context, d64Var.a, iyb.a(a64Var, d64Var), new w1c(this, z54Var, 4));
                break;
        }
    }

    @Override // defpackage.p45
    public final void g(Activity activity, t54 t54Var) {
        switch (this.f4443h) {
            case 0:
                AdManagerInterstitialAd adManagerInterstitialAd = this.f4444i;
                if (adManagerInterstitialAd == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM interstitial object is null or not loaded"));
                } else {
                    adManagerInterstitialAd.setFullScreenContentCallback(new g1c(t54Var, 0));
                    this.f4444i.show(activity);
                }
                break;
            case 1:
                AdManagerInterstitialAd adManagerInterstitialAd2 = this.f4444i;
                if (adManagerInterstitialAd2 == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM interstitial object is null or not loaded"));
                } else {
                    adManagerInterstitialAd2.setFullScreenContentCallback(new g1c(t54Var, 1));
                    this.f4444i.show(activity);
                }
                break;
            default:
                AdManagerInterstitialAd adManagerInterstitialAd3 = this.f4444i;
                if (adManagerInterstitialAd3 == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM interstitial object is null or not loaded"));
                } else {
                    adManagerInterstitialAd3.setFullScreenContentCallback(new g1c(t54Var, 2));
                    this.f4444i.show(activity);
                }
                break;
        }
    }
}
