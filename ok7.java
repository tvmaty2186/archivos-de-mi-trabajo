package defpackage;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ok7 implements MediationRewardedAd {
    public final MediationAdLoadCallback a;
    public final pk7 b;
    public final ek7 c;
    public MediationRewardedAdCallback d;
    public PAGRewardedAd e;

    public ok7(MediationAdLoadCallback mediationAdLoadCallback, gk7 gk7Var, pk7 pk7Var, ek7 ek7Var) {
        this.a = mediationAdLoadCallback;
        this.b = pk7Var;
        this.c = ek7Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public final void showAd(Context context) {
        this.e.setAdInteractionListener(new cf(this, 11));
        boolean z = context instanceof Activity;
        PAGRewardedAd pAGRewardedAd = this.e;
        if (z) {
            pAGRewardedAd.show((Activity) context);
        } else {
            pAGRewardedAd.show(null);
        }
    }
}
