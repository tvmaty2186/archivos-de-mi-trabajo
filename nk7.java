package defpackage;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nk7 implements PAGRewardedAdLoadListener {
    public final /* synthetic */ zj7 a;

    public nk7(zj7 zj7Var) {
        this.a = zj7Var;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public final void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        ok7 ok7Var = (ok7) this.a.e;
        ok7Var.d = (MediationRewardedAdCallback) ok7Var.a.onSuccess(ok7Var);
        ok7Var.e = pAGRewardedAd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
    public final void onError(int i2, String str) {
        AdError adErrorQ = gf8.q(i2, str);
        adErrorQ.toString();
        ((ok7) this.a.e).a.onFailure(adErrorQ);
    }
}
