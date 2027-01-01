package defpackage;

import com.applovin.impl.x2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppLovinAdRewardListener b;
    public final /* synthetic */ AppLovinAd c;
    public final /* synthetic */ Map d;

    public /* synthetic */ o7c(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map, int i2) {
        this.a = i2;
        this.b = appLovinAdRewardListener;
        this.c = appLovinAd;
        this.d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Map map = this.d;
        AppLovinAd appLovinAd = this.c;
        AppLovinAdRewardListener appLovinAdRewardListener = this.b;
        switch (i2) {
            case 0:
                x2.d(appLovinAdRewardListener, appLovinAd, map);
                break;
            case 1:
                x2.e(appLovinAdRewardListener, appLovinAd, map);
                break;
            default:
                x2.f(appLovinAdRewardListener, appLovinAd, map);
                break;
        }
    }
}
