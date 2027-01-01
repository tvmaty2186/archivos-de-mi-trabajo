package defpackage;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class esa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ IUnityAdsInitializationListener b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ esa(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th, int i2) {
        this.a = i2;
        this.b = iUnityAdsInitializationListener;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Throwable th = this.c;
        IUnityAdsInitializationListener iUnityAdsInitializationListener = this.b;
        switch (i2) {
            case 0:
                UnityAds.initialize$lambda$9$lambda$8$lambda$7(iUnityAdsInitializationListener, th);
                break;
            default:
                UnityAds.initialize$lambda$4$lambda$3$lambda$2(iUnityAdsInitializationListener, th);
                break;
        }
    }
}
