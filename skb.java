package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.vungle.ads.AdConfig;
import com.vungle.ads.RewardedAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class skb implements okb {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ VungleMediationAdapter c;

    public skb(VungleMediationAdapter vungleMediationAdapter, Context context, String str) {
        this.c = vungleMediationAdapter;
        this.a = context;
        this.b = str;
    }

    @Override // defpackage.okb
    public final void a() {
        VungleMediationAdapter vungleMediationAdapter = this.c;
        nkb nkbVar = vungleMediationAdapter.vungleFactory;
        AdConfig adConfig = vungleMediationAdapter.adConfig;
        nkbVar.getClass();
        Context context = this.a;
        context.getClass();
        String str = this.b;
        str.getClass();
        adConfig.getClass();
        vungleMediationAdapter.rewardedAd = new RewardedAd(context, str, adConfig);
        vungleMediationAdapter.rewardedAd.setAdListener(vungleMediationAdapter);
        vungleMediationAdapter.rewardedAd.setAdapterAdFormat("VungleMediationAdapter-rewarded");
        if (!TextUtils.isEmpty(vungleMediationAdapter.userId)) {
            vungleMediationAdapter.rewardedAd.setUserId(vungleMediationAdapter.userId);
        }
        vungleMediationAdapter.rewardedAd.load();
    }

    @Override // defpackage.okb
    public final void b(AdError adError) {
        adError.toString();
        this.c.mediationAdLoadCallback.onFailure(adError);
    }
}
