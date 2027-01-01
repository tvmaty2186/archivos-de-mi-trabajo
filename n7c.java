package defpackage;

import com.applovin.impl.x2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ MaxAdListener c;
    public final /* synthetic */ MaxAd d;

    public /* synthetic */ n7c(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, int i2) {
        this.a = i2;
        this.b = z;
        this.c = maxAdListener;
        this.d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MaxAd maxAd = this.d;
        MaxAdListener maxAdListener = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                x2.e(z, maxAdListener, maxAd);
                break;
            case 1:
                x2.f(z, maxAdListener, maxAd);
                break;
            case 2:
                x2.c(z, maxAdListener, maxAd);
                break;
            default:
                x2.a(z, maxAdListener, maxAd);
                break;
        }
    }
}
