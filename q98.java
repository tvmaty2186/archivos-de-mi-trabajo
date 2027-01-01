package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q98 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z98 b;

    public /* synthetic */ q98(z98 z98Var, int i2) {
        this.a = i2;
        this.b = z98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        z98 z98Var = this.b;
        switch (i2) {
            case 0:
                z98Var.o();
                break;
            case 1:
                if (!z98Var.P) {
                    he6 he6Var = z98Var.s;
                    he6Var.getClass();
                    he6Var.h(z98Var);
                }
                break;
            default:
                z98Var.J = true;
                break;
        }
    }
}
