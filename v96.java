package defpackage;

import com.applovin.impl.mediation.ads.MaxAdViewImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v96 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaxAdViewImpl b;

    public /* synthetic */ v96(MaxAdViewImpl maxAdViewImpl, int i2) {
        this.a = i2;
        this.b = maxAdViewImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MaxAdViewImpl maxAdViewImpl = this.b;
        switch (i2) {
            case 0:
                maxAdViewImpl.g();
                break;
            default:
                maxAdViewImpl.c();
                break;
        }
    }
}
