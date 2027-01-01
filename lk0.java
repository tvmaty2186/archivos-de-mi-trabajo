package defpackage;

import android.content.Context;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRewardedListener;
import io.bidmachine.IAd;
import io.bidmachine.RendererConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lk0 implements MediationRewardedAd, AdRequest.AdRequestListener, AdListener, AdFullScreenListener, AdRewardedListener {
    public final MediationAdLoadCallback a;
    public final String b;
    public final String c;
    public final dz8 d;
    public az8 e;
    public MediationRewardedAdCallback f;

    public lk0(MediationAdLoadCallback mediationAdLoadCallback, String str, String str2, AdPlacementConfig adPlacementConfig) {
        this.a = mediationAdLoadCallback;
        this.b = str;
        this.c = str2;
        this.d = new dz8(adPlacementConfig);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdClicked(IAd iAd) {
        ((az8) iAd).getClass();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    @Override // io.bidmachine.AdFullScreenListener
    public final void onAdClosed(IAd iAd, boolean z) {
        ((az8) iAd).getClass();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdClosed();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdExpired(IAd iAd) {
        ((az8) iAd).getClass();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdImpression(IAd iAd) {
        ((az8) iAd).getClass();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdImpression();
        }
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.f;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onAdOpened();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoadFailed(IAd iAd, eb0 eb0Var) {
        az8 az8Var = (az8) iAd;
        az8Var.getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        az8Var.destroy();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoaded(IAd iAd) {
        ((az8) iAd).getClass();
        this.f = (MediationRewardedAdCallback) this.a.onSuccess(this);
    }

    @Override // io.bidmachine.AdRewardedListener
    public final void onAdRewarded(IAd iAd) {
        ((az8) iAd).getClass();
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onUserEarnedReward();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdShowFailed(IAd iAd, eb0 eb0Var) {
        ((az8) iAd).getClass();
        eb0Var.getClass();
        AdError adError = new AdError(eb0Var.a, eb0Var.b, "io.bidmachine");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestExpired(AdRequest adRequest) {
        ez8 ez8Var = (ez8) adRequest;
        ez8Var.getClass();
        this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
        ez8Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestFailed(AdRequest adRequest, eb0 eb0Var) {
        ez8 ez8Var = (ez8) adRequest;
        ez8Var.getClass();
        eb0Var.getClass();
        this.a.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        ez8Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestSuccess(AdRequest adRequest, w10 w10Var) {
        ez8 ez8Var = (ez8) adRequest;
        ez8Var.getClass();
        w10Var.getClass();
        if (ez8Var.isExpired()) {
            this.a.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
            ez8Var.destroy();
            return;
        }
        az8 az8Var = this.e;
        if (az8Var == null) {
            Intrinsics.h("bidMachineRewardedAd");
            throw null;
        }
        az8Var.setRendererConfiguration(new RendererConfiguration(qub.n("google_watermark", this.c)));
        az8 az8Var2 = this.e;
        if (az8Var2 == null) {
            Intrinsics.h("bidMachineRewardedAd");
            throw null;
        }
        az8Var2.setListener(this);
        az8 az8Var3 = this.e;
        if (az8Var3 != null) {
            az8Var3.load(ez8Var);
        } else {
            Intrinsics.h("bidMachineRewardedAd");
            throw null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        context.getClass();
        az8 az8Var = this.e;
        if (az8Var == null) {
            Intrinsics.h("bidMachineRewardedAd");
            throw null;
        }
        if (az8Var.canShow()) {
            az8 az8Var2 = this.e;
            if (az8Var2 != null) {
                az8Var2.show();
                return;
            } else {
                Intrinsics.h("bidMachineRewardedAd");
                throw null;
            }
        }
        AdError adError = new AdError(105, BidMachineMediationAdapter.ERROR_MSG_COULD_NOT_SHOW_FULLSCREEN_AD, "io.bidmachine");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.f;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }
}
