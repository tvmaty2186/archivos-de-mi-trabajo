package defpackage;

import com.unity3d.ads.IUnityAdsTokenListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dsa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ IUnityAdsTokenListener b;

    public /* synthetic */ dsa(IUnityAdsTokenListener iUnityAdsTokenListener, int i2) {
        this.a = i2;
        this.b = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        IUnityAdsTokenListener iUnityAdsTokenListener = this.b;
        switch (i2) {
            case 0:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
            default:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
        }
    }
}
