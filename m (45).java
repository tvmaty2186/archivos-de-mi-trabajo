package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AFj1sSDK b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ m(AFj1sSDK aFj1sSDK, Runnable runnable, int i2) {
        this.a = i2;
        this.b = aFj1sSDK;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Runnable runnable = this.c;
        AFj1sSDK aFj1sSDK = this.b;
        switch (i2) {
            case 0:
                aFj1sSDK.areAllFieldsValid(runnable);
                break;
            case 1:
                aFj1sSDK.getMonetizationNetwork(runnable);
                break;
            case 2:
                aFj1sSDK.AFAdRevenueData(runnable);
                break;
            default:
                aFj1sSDK.getMediationNetwork(runnable);
                break;
        }
    }
}
