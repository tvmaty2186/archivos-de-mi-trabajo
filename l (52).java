package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AFj1nSDK b;

    public /* synthetic */ l(AFj1nSDK aFj1nSDK, int i2) {
        this.a = i2;
        this.b = aFj1nSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AFj1nSDK aFj1nSDK = this.b;
        switch (i2) {
            case 0:
                aFj1nSDK.areAllFieldsValid();
                break;
            case 1:
                aFj1nSDK.component3();
                break;
            default:
                aFj1nSDK.component1();
                break;
        }
    }
}
