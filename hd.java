package defpackage;

import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.util.g;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hd implements uc {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final /* synthetic */ b b;

    public hd(b bVar) {
        this.b = bVar;
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        str2.getClass();
        adFormat.getClass();
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        str.getClass();
        adFormat.getClass();
    }

    @Override // defpackage.uc
    public final void t(String str) {
        str.getClass();
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        if (this.a.compareAndSet(false, true)) {
            b.a(this.b);
            g gVar = g.a;
            g.X(Long.valueOf(System.currentTimeMillis()), "cms_splash_last_show_time");
        }
    }
}
