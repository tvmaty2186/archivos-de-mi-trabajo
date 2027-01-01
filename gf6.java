package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class gf6 implements xo1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u13 b;
    public final /* synthetic */ ew5 c;
    public final /* synthetic */ xd6 d;

    public /* synthetic */ gf6(u13 u13Var, ew5 ew5Var, xd6 xd6Var, int i2) {
        this.a = i2;
        this.b = u13Var;
        this.c = ew5Var;
        this.d = xd6Var;
    }

    @Override // defpackage.xo1
    public final void accept(Object obj) {
        int i2 = this.a;
        xd6 xd6Var = this.d;
        ew5 ew5Var = this.c;
        u13 u13Var = this.b;
        kf6 kf6Var = (kf6) obj;
        switch (i2) {
            case 0:
                kf6Var.e(u13Var.a, u13Var.b, ew5Var, xd6Var);
                break;
            default:
                kf6Var.x(u13Var.a, u13Var.b, ew5Var, xd6Var);
                break;
        }
    }
}
