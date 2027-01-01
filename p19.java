package defpackage;

import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p19 implements RewardItem {
    public final /* synthetic */ com.cms.ad.sdk.api.reward.RewardItem a;

    public p19(com.cms.ad.sdk.api.reward.RewardItem rewardItem) {
        this.a = rewardItem;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public final int getAmount() {
        return this.a.getAmount();
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    /* JADX INFO: renamed from: getType */
    public final String mo484getType() {
        return this.a.getType();
    }
}
