package com.appsflyer;

import com.appsflyer.internal.AFg1gSDK;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AFg1gSDK[] b;

    public /* synthetic */ b(AFg1gSDK[] aFg1gSDKArr, int i2) {
        this.a = i2;
        this.b = aFg1gSDKArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AFg1gSDK[] aFg1gSDKArr = this.b;
        switch (i2) {
            case 0:
                AFLogger.getMonetizationNetwork(aFg1gSDKArr);
                break;
            default:
                AFLogger.AFAdRevenueData(aFg1gSDKArr);
                break;
        }
    }
}
