package defpackage;

import com.applovin.impl.x2;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppLovinBidTokenCollectionListener b;
    public final /* synthetic */ String c;

    public /* synthetic */ u7c(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str, int i2) {
        this.a = i2;
        this.b = appLovinBidTokenCollectionListener;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener = this.b;
        switch (i2) {
            case 0:
                x2.c(appLovinBidTokenCollectionListener, str);
                break;
            default:
                x2.d(appLovinBidTokenCollectionListener, str);
                break;
        }
    }
}
