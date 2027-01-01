package defpackage;

import com.applovin.impl.y1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c8c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y1 b;

    public /* synthetic */ c8c(y1 y1Var, int i2) {
        this.a = i2;
        this.b = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        y1 y1Var = this.b;
        switch (i2) {
            case 0:
                y1Var.j();
                break;
            default:
                y1Var.k();
                break;
        }
    }
}
