package defpackage;

import com.applovin.impl.g3;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aa6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaxFullscreenAdImpl b;
    public final /* synthetic */ g3 c;

    public /* synthetic */ aa6(MaxFullscreenAdImpl maxFullscreenAdImpl, g3 g3Var, int i2) {
        this.a = i2;
        this.b = maxFullscreenAdImpl;
        this.c = g3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        g3 g3Var = this.c;
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.b;
        switch (i2) {
            case 0:
                maxFullscreenAdImpl.b(g3Var);
                break;
            default:
                maxFullscreenAdImpl.a(g3Var);
                break;
        }
    }
}
