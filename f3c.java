package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f3c extends p45 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RewardedAd f2736i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f3c(a64 a64Var, AdsFormat adsFormat, d64 d64Var, int i2) {
        super(a64Var, adsFormat, d64Var);
        this.f2735h = i2;
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void b() {
        switch (this.f2735h) {
            case 0:
                RewardedAd rewardedAd = this.f2736i;
                if (rewardedAd != null) {
                    rewardedAd.setFullScreenContentCallback(null);
                    this.f2736i = null;
                }
                break;
            case 1:
                RewardedAd rewardedAd2 = this.f2736i;
                if (rewardedAd2 != null) {
                    rewardedAd2.setFullScreenContentCallback(null);
                    this.f2736i = null;
                }
                break;
            default:
                RewardedAd rewardedAd3 = this.f2736i;
                if (rewardedAd3 != null) {
                    rewardedAd3.setFullScreenContentCallback(null);
                    this.f2736i = null;
                }
                break;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void d(Context context, z54 z54Var) {
        int i2 = this.f2735h;
        a64 a64Var = this.b;
        d64 d64Var = this.d;
        switch (i2) {
            case 0:
                RewardedAd.load(context, d64Var.a, ezb.a(a64Var, d64Var), (RewardedAdLoadCallback) new q2c(this, z54Var, 5));
                break;
            case 1:
                RewardedAd.load(context, d64Var.a, fzb.a(a64Var, d64Var), (RewardedAdLoadCallback) new q2c(this, z54Var, 3));
                break;
            default:
                RewardedAd.load(context, d64Var.a, iyb.a(a64Var, d64Var), (RewardedAdLoadCallback) new q2c(this, z54Var, 4));
                break;
        }
    }

    @Override // defpackage.p45
    public final void g(Activity activity, t54 t54Var) {
        int i2 = 18;
        switch (this.f2735h) {
            case 0:
                RewardedAd rewardedAd = this.f2736i;
                if (rewardedAd == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM rewarded object is null or not loaded"));
                } else {
                    rewardedAd.setFullScreenContentCallback(new g1c(t54Var, 0));
                    this.f2736i.show(activity, new ql4(i2));
                }
                break;
            case 1:
                RewardedAd rewardedAd2 = this.f2736i;
                if (rewardedAd2 == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM rewarded object is null or not loaded"));
                } else {
                    rewardedAd2.setFullScreenContentCallback(new g1c(t54Var, 1));
                    this.f2736i.show(activity, new nl4(i2));
                }
                break;
            default:
                RewardedAd rewardedAd3 = this.f2736i;
                if (rewardedAd3 == null) {
                    ((AdProcessCallback) ((ve) t54Var.a).b).processShowFail(eb0.c("InternalGAM rewarded object is null or not loaded"));
                } else {
                    rewardedAd3.setFullScreenContentCallback(new g1c(t54Var, 2));
                    this.f2736i.show(activity, new ol4(i2));
                }
                break;
        }
    }
}
