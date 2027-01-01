package defpackage;

import com.applovin.impl.f3;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w96 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaxAdViewImpl b;
    public final /* synthetic */ f3 c;

    public /* synthetic */ w96(MaxAdViewImpl maxAdViewImpl, f3 f3Var, int i2) {
        this.a = i2;
        this.b = maxAdViewImpl;
        this.c = f3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        f3 f3Var = this.c;
        MaxAdViewImpl maxAdViewImpl = this.b;
        switch (i2) {
            case 0:
                maxAdViewImpl.b(f3Var);
                break;
            default:
                maxAdViewImpl.a(f3Var);
                break;
        }
    }
}
