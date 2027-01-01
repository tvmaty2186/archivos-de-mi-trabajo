package defpackage;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hk7 implements PAGInterstitialAdLoadListener {
    public final /* synthetic */ zj7 a;

    public hk7(zj7 zj7Var) {
        this.a = zj7Var;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
        ik7 ik7Var = (ik7) this.a.e;
        ik7Var.d = (MediationInterstitialAdCallback) ik7Var.a.onSuccess(ik7Var);
        ik7Var.e = pAGInterstitialAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public final void onError(int i2, String str) {
        AdError adErrorQ = gf8.q(i2, str);
        adErrorQ.toString();
        ((ik7) this.a.e).a.onFailure(adErrorQ);
    }
}
