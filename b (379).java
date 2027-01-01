package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoadListener b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ b(LoadListener loadListener, Throwable th, int i2) {
        this.a = i2;
        this.b = loadListener;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Throwable th = this.c;
        LoadListener loadListener = this.b;
        switch (i2) {
            case 0:
                InterstitialAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(loadListener, th);
                break;
            case 1:
                RewardedAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(loadListener, th);
                break;
            default:
                RewardedOffersAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(loadListener, th);
                break;
        }
    }
}
