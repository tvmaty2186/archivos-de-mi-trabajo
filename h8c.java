package defpackage;

import com.applovin.impl.z1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h8c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z1 b;

    public /* synthetic */ h8c(z1 z1Var, int i2) {
        this.a = i2;
        this.b = z1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        z1 z1Var = this.b;
        switch (i2) {
            case 0:
                z1Var.G();
                break;
            case 1:
                z1Var.H();
                break;
            case 2:
                z1Var.I();
                break;
            default:
                z1Var.F();
                break;
        }
    }
}
