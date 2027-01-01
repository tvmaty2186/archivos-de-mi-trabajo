package defpackage;

import android.content.Context;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.IAd;
import io.bidmachine.RendererConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fk0 implements MediationInterstitialAd, AdRequest.AdRequestListener, AdListener, AdFullScreenListener {
    public final MediationAdLoadCallback a;
    public final String b;
    public final String c;
    public final e55 d;
    public z45 e;
    public MediationInterstitialAdCallback f;

    public fk0(MediationAdLoadCallback mediationAdLoadCallback, String str, String str2, AdPlacementConfig adPlacementConfig) {
        this.a = mediationAdLoadCallback;
        this.b = str;
        this.c = str2;
        this.d = new e55(adPlacementConfig);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdClicked(IAd iAd) {
        ((z45) iAd).getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    @Override // io.bidmachine.AdFullScreenListener
    public final void onAdClosed(IAd iAd, boolean z) {
        ((z45) iAd).getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdExpired(IAd iAd) {
        ((z45) iAd).getClass();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdImpression(IAd iAd) {
        ((z45) iAd).getClass();
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdImpression();
        }
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.f;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.onAdOpened();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoadFailed(IAd iAd, eb0 eb0Var) {
        z45 z45Var = (z45) iAd;
        z45Var.getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        z45Var.destroy();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoaded(IAd iAd) {
        ((z45) iAd).getClass();
        this.f = (MediationInterstitialAdCallback) this.a.onSuccess(this);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdShowFailed(IAd iAd, eb0 eb0Var) {
        ((z45) iAd).getClass();
        eb0Var.getClass();
        AdError adError = new AdError(eb0Var.a, eb0Var.b, "io.bidmachine");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestExpired(AdRequest adRequest) {
        f55 f55Var = (f55) adRequest;
        f55Var.getClass();
        this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
        f55Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestFailed(AdRequest adRequest, eb0 eb0Var) {
        f55 f55Var = (f55) adRequest;
        f55Var.getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        f55Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestSuccess(AdRequest adRequest, w10 w10Var) {
        f55 f55Var = (f55) adRequest;
        f55Var.getClass();
        w10Var.getClass();
        if (f55Var.isExpired()) {
            this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
            f55Var.destroy();
            return;
        }
        z45 z45Var = this.e;
        if (z45Var == null) {
            Intrinsics.h("bidMachineInterstitialAd");
            throw null;
        }
        z45Var.setRendererConfiguration(new RendererConfiguration(qub.n("google_watermark", this.c)));
        z45 z45Var2 = this.e;
        if (z45Var2 == null) {
            Intrinsics.h("bidMachineInterstitialAd");
            throw null;
        }
        z45Var2.setListener(this);
        z45 z45Var3 = this.e;
        if (z45Var3 != null) {
            z45Var3.load(f55Var);
        } else {
            Intrinsics.h("bidMachineInterstitialAd");
            throw null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public final void showAd(Context context) {
        context.getClass();
        z45 z45Var = this.e;
        if (z45Var == null) {
            Intrinsics.h("bidMachineInterstitialAd");
            throw null;
        }
        if (z45Var.canShow()) {
            z45 z45Var2 = this.e;
            if (z45Var2 != null) {
                z45Var2.show();
                return;
            } else {
                Intrinsics.h("bidMachineInterstitialAd");
                throw null;
            }
        }
        AdError adError = new AdError(105, BidMachineMediationAdapter.ERROR_MSG_COULD_NOT_SHOW_FULLSCREEN_AD, "io.bidmachine");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
    }
}
