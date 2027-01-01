package defpackage;

import com.applovin.impl.j0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ j0 b;

    public /* synthetic */ b5c(j0 j0Var, int i2) {
        this.a = i2;
        this.b = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        j0 j0Var = this.b;
        switch (i2) {
            case 0:
                j0Var.e();
                break;
            case 1:
                j0Var.f();
                break;
            case 2:
                j0Var.a();
                break;
            default:
                j0Var.d();
                break;
        }
    }
}
