package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r98 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ aa8 b;

    public /* synthetic */ r98(aa8 aa8Var, int i2) {
        this.a = i2;
        this.b = aa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        aa8 aa8Var = this.b;
        switch (i2) {
            case 0:
                aa8Var.l();
                break;
            case 1:
                if (!aa8Var.L) {
                    ie6 ie6Var = aa8Var.q;
                    ie6Var.getClass();
                    ie6Var.c(aa8Var);
                }
                break;
            default:
                aa8Var.F = true;
                break;
        }
    }
}
