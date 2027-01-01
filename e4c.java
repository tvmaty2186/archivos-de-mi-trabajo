package defpackage;

import com.applovin.impl.f2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e4c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f2 b;

    public /* synthetic */ e4c(f2 f2Var, int i2) {
        this.a = i2;
        this.b = f2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        f2 f2Var = this.b;
        switch (i2) {
            case 0:
                f2Var.L();
                break;
            case 1:
                f2Var.K();
                break;
            case 2:
                f2Var.P();
                break;
            case 3:
                f2Var.N();
                break;
            case 4:
                f2Var.I();
                break;
            case 5:
                f2Var.J();
                break;
            default:
                f2Var.M();
                break;
        }
    }
}
