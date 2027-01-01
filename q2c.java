package defpackage;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import io.bidmachine.ExpirationHandler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q2c extends RewardedAdLoadCallback {
    public final /* synthetic */ int a;
    public final Object b;
    public final ExpirationHandler.Listener c;

    public /* synthetic */ q2c(ExpirationHandler.Listener listener, Object obj, int i2) {
        this.a = i2;
        this.c = listener;
        this.b = obj;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int i2 = this.a;
        ExpirationHandler.Listener listener = this.c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((z2c) listener).g(new a2c(15, this, loadAdError));
                break;
            case 1:
                ((a3c) listener).g(new a2c(13, this, loadAdError));
                break;
            case 2:
                ((y2c) listener).g(new a2c(14, this, loadAdError));
                break;
            case 3:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            case 4:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            default:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(RewardedAd rewardedAd) {
        int i2 = this.a;
        Object obj = this.b;
        ExpirationHandler.Listener listener = this.c;
        switch (i2) {
            case 0:
                RewardedAd rewardedAd2 = rewardedAd;
                z2c z2cVar = (z2c) listener;
                rewardedAd2.setOnPaidEventListener(new s2c(z2cVar));
                z2cVar.k = rewardedAd2;
                z2cVar.g(new a2c(12, this, rewardedAd2));
                break;
            case 1:
                RewardedAd rewardedAd3 = rewardedAd;
                a3c a3cVar = (a3c) listener;
                rewardedAd3.setOnPaidEventListener(new t2c(a3cVar));
                a3cVar.k = rewardedAd3;
                a3cVar.g(new a2c(16, this, rewardedAd3));
                break;
            case 2:
                RewardedAd rewardedAd4 = rewardedAd;
                y2c y2cVar = (y2c) listener;
                rewardedAd4.setOnPaidEventListener(new v2c(y2cVar));
                y2cVar.k = rewardedAd4;
                y2cVar.g(new a2c(17, this, rewardedAd4));
                break;
            case 3:
                f3c f3cVar = (f3c) listener;
                f3cVar.f2736i = rewardedAd;
                f3cVar.e();
                ((z54) obj).b();
                break;
            case 4:
                f3c f3cVar2 = (f3c) listener;
                f3cVar2.f2736i = rewardedAd;
                f3cVar2.e();
                ((z54) obj).b();
                break;
            default:
                f3c f3cVar3 = (f3c) listener;
                f3cVar3.f2736i = rewardedAd;
                f3cVar3.e();
                ((z54) obj).b();
                break;
        }
    }
}
