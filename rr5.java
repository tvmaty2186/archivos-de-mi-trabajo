package defpackage;

import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rr5 {
    public final qr5 a;
    public final Lifecycle$State b;
    public final iw2 c;
    public final gk1 d;

    public rr5(qr5 qr5Var, Lifecycle$State lifecycle$State, iw2 iw2Var, xh5 xh5Var) {
        qr5Var.getClass();
        lifecycle$State.getClass();
        iw2Var.getClass();
        this.a = qr5Var;
        this.b = lifecycle$State;
        this.c = iw2Var;
        gk1 gk1Var = new gk1(1, this, xh5Var);
        this.d = gk1Var;
        if (qr5Var.b() != Lifecycle$State.DESTROYED) {
            qr5Var.a(gk1Var);
        } else {
            xh5Var.h(null);
            a();
        }
    }

    public final void a() {
        this.a.c(this.d);
        iw2 iw2Var = this.c;
        iw2Var.b = true;
        iw2Var.a();
    }
}
