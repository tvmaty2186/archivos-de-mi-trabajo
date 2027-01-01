package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ar3 extends br3 {
    public final /* synthetic */ int e;
    public final /* synthetic */ er3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar3(er3 er3Var, int i2) {
        super(er3Var);
        this.e = i2;
        this.f = er3Var;
    }

    @Override // defpackage.br3
    public final float a() {
        float f;
        float f2;
        int i2 = this.e;
        er3 er3Var = this.f;
        switch (i2) {
            case 0:
                f = er3Var.f2564h;
                f2 = er3Var.f2565i;
                break;
            case 1:
                f = er3Var.f2564h;
                f2 = er3Var.j;
                break;
            default:
                return er3Var.f2564h;
        }
        return f + f2;
    }
}
