package com.unity3d.ads;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return BannerAd$1$1.AnonymousClass2.emit$lambda$0((BannerAd) obj);
            case 1:
                return InterstitialAd$1$1.AnonymousClass2.emit$lambda$0((InterstitialAd) obj);
            case 2:
                return RewardedAd$1$1.AnonymousClass2.emit$lambda$0((RewardedAd) obj);
            default:
                return RewardedOffersAd$1$1.AnonymousClass2.emit$lambda$0((RewardedOffersAd) obj);
        }
    }
}
