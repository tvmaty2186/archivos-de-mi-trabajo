package defpackage;

import com.applovin.impl.k4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ k4 b;

    public /* synthetic */ j5c(k4 k4Var, int i2) {
        this.a = i2;
        this.b = k4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        k4 k4Var = this.b;
        switch (i2) {
            case 0:
                k4Var.d();
                break;
            case 1:
                k4Var.c();
                break;
            default:
                k4Var.b();
                break;
        }
    }
}
