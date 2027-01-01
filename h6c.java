package defpackage;

import com.applovin.impl.q4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ q4 b;

    public /* synthetic */ h6c(q4 q4Var, int i2) {
        this.a = i2;
        this.b = q4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        q4 q4Var = this.b;
        switch (i2) {
            case 0:
                q4Var.q();
                break;
            case 1:
                q4Var.p();
                break;
            case 2:
                q4Var.k();
                break;
            case 3:
                q4Var.r();
                break;
            case 4:
                q4Var.m();
                break;
            case 5:
                q4Var.s();
                break;
            case 6:
                q4Var.u();
                break;
            case 7:
                q4Var.t();
                break;
            case 8:
                q4Var.o();
                break;
            case 9:
                q4Var.n();
                break;
            default:
                q4Var.l();
                break;
        }
    }
}
