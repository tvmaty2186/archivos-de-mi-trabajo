package defpackage;

import com.applovin.impl.f1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d4c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f1 b;

    public /* synthetic */ d4c(f1 f1Var, int i2) {
        this.a = i2;
        this.b = f1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        f1 f1Var = this.b;
        switch (i2) {
            case 0:
                f1Var.j();
                break;
            case 1:
                f1Var.e();
                break;
            default:
                f1Var.i();
                break;
        }
    }
}
