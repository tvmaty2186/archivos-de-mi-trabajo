package defpackage;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.x2;
import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppLovinAdViewEventListener b;
    public final /* synthetic */ AppLovinAd c;
    public final /* synthetic */ AppLovinAdView d;

    public /* synthetic */ p7c(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, int i2) {
        this.a = i2;
        this.b = appLovinAdViewEventListener;
        this.c = appLovinAd;
        this.d = appLovinAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AppLovinAdView appLovinAdView = this.d;
        AppLovinAd appLovinAd = this.c;
        AppLovinAdViewEventListener appLovinAdViewEventListener = this.b;
        switch (i2) {
            case 0:
                x2.d(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
                break;
            case 1:
                x2.e(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
                break;
            default:
                x2.f(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
                break;
        }
    }
}
