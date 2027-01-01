package defpackage;

import com.applovin.impl.p2;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.x2;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.internal.ui.view.n;
import com.vungle.ads.internal.ui.z;
import com.vungle.ads.internal.y2;
import io.adjoe.foundation.x1;
import io.adjoe.foundation.y1;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q7c(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                x2.b((AppLovinAdClickListener) obj2, (AppLovinAd) obj);
                break;
            case 1:
                x2.a((AppLovinNativeAdLoadListener) obj2, (AppLovinError) obj);
                break;
            case 2:
                x2.b((AppLovinPostbackListener) obj2, (String) obj);
                break;
            case 3:
                x2.a((AppLovinNativeAdEventListener) obj2, (AppLovinNativeAd) obj);
                break;
            case 4:
                x2.b((p2) obj2, (String) obj);
                break;
            case 5:
                x2.b((AppLovinAdVideoPlaybackListener) obj2, (AppLovinAd) obj);
                break;
            case 6:
                ((x4) obj2).a((x4.b) obj);
                break;
            case 7:
                ((y1) obj2).f = (x1) obj;
                break;
            case 8:
                y2.a((BidTokenCallback) obj2, (Lazy) obj);
                break;
            default:
                z.a((n) obj2, (String) obj);
                break;
        }
    }
}
