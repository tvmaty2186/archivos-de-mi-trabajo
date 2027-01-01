package com.applovin.impl.sdk.nativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((AppLovinVastMediaView.e) obj).a();
                break;
            default:
                ((AppLovinVastMediaView.f) obj).a();
                break;
        }
    }
}
