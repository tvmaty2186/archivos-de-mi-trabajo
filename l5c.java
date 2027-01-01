package defpackage;

import com.applovin.impl.sdk.l;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;
    public final /* synthetic */ AppLovinSdk.SdkInitializationListener c;

    public /* synthetic */ l5c(l lVar, AppLovinSdk.SdkInitializationListener sdkInitializationListener, int i2) {
        this.a = i2;
        this.b = lVar;
        this.c = sdkInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AppLovinSdk.SdkInitializationListener sdkInitializationListener = this.c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.a(sdkInitializationListener);
                break;
            default:
                lVar.b(sdkInitializationListener);
                break;
        }
    }
}
