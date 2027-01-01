package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AFb1lSDK.getMonetizationNetwork((AFb1lSDK) obj);
                break;
            case 1:
                AFa1tSDK.getMediationNetwork((AFc1dSDK) obj);
                break;
            default:
                ((AFd1mSDK) obj).getRevenue();
                break;
        }
    }
}
