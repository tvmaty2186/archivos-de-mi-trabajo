package defpackage;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yj7 implements PAGAppOpenAdLoadListener {
    public final /* synthetic */ zj7 a;

    public yj7(zj7 zj7Var) {
        this.a = zj7Var;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
        ak7 ak7Var = (ak7) this.a.e;
        ak7Var.d = (MediationAppOpenAdCallback) ak7Var.a.onSuccess(ak7Var);
        ak7Var.e = pAGAppOpenAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public final void onError(int i2, String str) {
        AdError adErrorQ = gf8.q(i2, str);
        adErrorQ.toString();
        ((ak7) this.a.e).a.onFailure(adErrorQ);
    }
}
