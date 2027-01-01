package defpackage;

import android.net.Uri;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kk7 implements PAGNativeAdLoadListener {
    public final /* synthetic */ zj7 a;

    public kk7(zj7 zj7Var) {
        this.a = zj7Var;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGNativeAd pAGNativeAd) {
        PAGNativeAd pAGNativeAd2 = pAGNativeAd;
        mk7 mk7Var = (mk7) this.a.e;
        mk7Var.f = pAGNativeAd2;
        PAGNativeAdData nativeAdData = pAGNativeAd2.getNativeAdData();
        mk7Var.setHeadline(nativeAdData.getTitle());
        mk7Var.setBody(nativeAdData.getDescription());
        mk7Var.setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            mk7Var.setIcon(new lk7(Uri.parse(nativeAdData.getIcon().getImageUrl())));
        }
        mk7Var.setOverrideClickHandling(true);
        mk7Var.setMediaView(nativeAdData.getMediaView());
        mk7Var.setAdChoicesContent(nativeAdData.getAdLogoView());
        mk7Var.e = (MediationNativeAdCallback) mk7Var.a.onSuccess(mk7Var);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public final void onError(int i2, String str) {
        AdError adErrorQ = gf8.q(i2, str);
        adErrorQ.toString();
        ((mk7) this.a.e).a.onFailure(adErrorQ);
    }
}
