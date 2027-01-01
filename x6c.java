package defpackage;

import com.applovin.impl.t3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t3 b;

    public /* synthetic */ x6c(t3 t3Var, int i2) {
        this.a = i2;
        this.b = t3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        t3 t3Var = this.b;
        switch (i2) {
            case 0:
                t3Var.h();
                break;
            default:
                t3Var.d();
                break;
        }
    }
}
