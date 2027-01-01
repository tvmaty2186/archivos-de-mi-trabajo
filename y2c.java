package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ads.networks.gam_dynamic.f;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y2c extends v45 {
    public RewardedAd k;

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void b() {
        RewardedAd rewardedAd = this.k;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
            this.k.setOnPaidEventListener(null);
            this.k = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.e
    public final void d(Context context, f fVar) {
        Waterfall.Configuration.AdUnit adUnit = this.d;
        RewardedAd.load(context, adUnit.getAdUnitId(), g3c.a(adUnit), (RewardedAdLoadCallback) new q2c(this, fVar, 2));
    }

    @Override // defpackage.n45
    public final void i(Activity activity, u54 u54Var) {
        RewardedAd rewardedAd = this.k;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(new s0c(u54Var, 2));
            this.k.show(activity, new ll4(18));
        } else {
            ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(eb0.c("Internal GAM rewarded object is null or not loaded"));
        }
    }
}
