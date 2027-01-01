package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AFd1uSDK b;

    public /* synthetic */ i(AFd1uSDK aFd1uSDK, int i2) {
        this.a = i2;
        this.b = aFd1uSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AFd1uSDK aFd1uSDK = this.b;
        switch (i2) {
            case 0:
                AFd1uSDK.AFAdRevenueData(aFd1uSDK);
                break;
            case 1:
                AFd1uSDK.getCurrencyIso4217Code(aFd1uSDK);
                break;
            default:
                AFd1uSDK.getMonetizationNetwork(aFd1uSDK);
                break;
        }
    }
}
