package defpackage;

import com.applovin.impl.d2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x2c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d2 b;

    public /* synthetic */ x2c(d2 d2Var, int i2) {
        this.a = i2;
        this.b = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        d2 d2Var = this.b;
        switch (i2) {
            case 0:
                d2Var.K();
                break;
            case 1:
                d2Var.J();
                break;
            case 2:
                d2Var.M();
                break;
            case 3:
                d2Var.I();
                break;
            case 4:
                d2Var.H();
                break;
            case 5:
                d2Var.O();
                break;
            default:
                d2Var.L();
                break;
        }
    }
}
