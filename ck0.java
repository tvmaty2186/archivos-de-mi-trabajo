package defpackage;

import android.view.View;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import io.bidmachine.AdListener;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.IAd;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.banner.BannerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ck0 implements MediationBannerAd, AdRequest.AdRequestListener, AdListener {
    public final MediationAdLoadCallback a;
    public final String b;
    public final String c;
    public MediationBannerAdCallback d;
    public final lc0 e;
    public BannerView f;

    public ck0(MediationAdLoadCallback mediationAdLoadCallback, String str, String str2, AdPlacementConfig adPlacementConfig) {
        mediationAdLoadCallback.getClass();
        str.getClass();
        str2.getClass();
        adPlacementConfig.getClass();
        this.a = mediationAdLoadCallback;
        this.b = str;
        this.c = str2;
        this.e = new lc0(adPlacementConfig);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public final View getView() {
        BannerView bannerView = this.f;
        if (bannerView != null) {
            return bannerView;
        }
        Intrinsics.h("adView");
        throw null;
    }

    @Override // io.bidmachine.AdListener
    public final void onAdClicked(IAd iAd) {
        ((BannerView) iAd).getClass();
        MediationBannerAdCallback mediationBannerAdCallback = this.d;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
        MediationBannerAdCallback mediationBannerAdCallback2 = this.d;
        if (mediationBannerAdCallback2 != null) {
            mediationBannerAdCallback2.onAdOpened();
        }
        MediationBannerAdCallback mediationBannerAdCallback3 = this.d;
        if (mediationBannerAdCallback3 != null) {
            mediationBannerAdCallback3.onAdLeftApplication();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdExpired(IAd iAd) {
        ((BannerView) iAd).getClass();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdImpression(IAd iAd) {
        ((BannerView) iAd).getClass();
        MediationBannerAdCallback mediationBannerAdCallback = this.d;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoadFailed(IAd iAd, eb0 eb0Var) {
        ((BannerView) iAd).getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        BannerView bannerView = this.f;
        if (bannerView != null) {
            bannerView.destroy();
        } else {
            Intrinsics.h("adView");
            throw null;
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoaded(IAd iAd) {
        ((BannerView) iAd).getClass();
        this.d = (MediationBannerAdCallback) this.a.onSuccess(this);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdShowFailed(IAd iAd, eb0 eb0Var) {
        ((BannerView) iAd).getClass();
        eb0Var.getClass();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestExpired(AdRequest adRequest) {
        nc0 nc0Var = (nc0) adRequest;
        nc0Var.getClass();
        this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
        nc0Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestFailed(AdRequest adRequest, eb0 eb0Var) {
        nc0 nc0Var = (nc0) adRequest;
        nc0Var.getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        nc0Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestSuccess(AdRequest adRequest, w10 w10Var) {
        nc0 nc0Var = (nc0) adRequest;
        nc0Var.getClass();
        w10Var.getClass();
        if (nc0Var.isExpired()) {
            this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
            nc0Var.destroy();
            return;
        }
        BannerView bannerView = this.f;
        if (bannerView == null) {
            Intrinsics.h("adView");
            throw null;
        }
        bannerView.setRendererConfiguration(new RendererConfiguration(qub.n("google_watermark", this.c)));
        BannerView bannerView2 = this.f;
        if (bannerView2 != null) {
            bannerView2.load(nc0Var);
        } else {
            Intrinsics.h("adView");
            throw null;
        }
    }
}
