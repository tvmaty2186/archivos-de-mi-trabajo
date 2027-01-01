package defpackage;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bk7 implements PAGBannerAdLoadListener {
    public final /* synthetic */ ck7 a;

    public bk7(ck7 ck7Var) {
        this.a = ck7Var;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGBannerAd pAGBannerAd) {
        PAGBannerAd pAGBannerAd2 = pAGBannerAd;
        dk7 dk7Var = this.a.e;
        pAGBannerAd2.setAdInteractionListener(dk7Var);
        dk7Var.e.addView(pAGBannerAd2.getBannerView());
        dk7Var.d = (MediationBannerAdCallback) dk7Var.a.onSuccess(dk7Var);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public final void onError(int i2, String str) {
        AdError adErrorQ = gf8.q(i2, str);
        adErrorQ.toString();
        this.a.e.a.onFailure(adErrorQ);
    }
}
