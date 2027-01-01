package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class df6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ v13 b;
    public final /* synthetic */ lf6 c;
    public final /* synthetic */ fw5 d;
    public final /* synthetic */ yd6 e;

    public /* synthetic */ df6(v13 v13Var, lf6 lf6Var, fw5 fw5Var, yd6 yd6Var, int i2) {
        this.a = i2;
        this.b = v13Var;
        this.c = lf6Var;
        this.d = fw5Var;
        this.e = yd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        yd6 yd6Var = this.e;
        fw5 fw5Var = this.d;
        lf6 lf6Var = this.c;
        v13 v13Var = this.b;
        switch (i2) {
            case 0:
                lf6Var.v(v13Var.a, v13Var.b, fw5Var, yd6Var);
                break;
            case 1:
                lf6Var.u(v13Var.a, v13Var.b, fw5Var, yd6Var);
                break;
            default:
                lf6Var.s(v13Var.a, v13Var.b, fw5Var, yd6Var);
                break;
        }
    }
}
