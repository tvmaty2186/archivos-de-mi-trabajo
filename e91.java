package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e91 implements ax2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zr6 b;
    public final /* synthetic */ kr6 c;

    public /* synthetic */ e91(kr6 kr6Var, zr6 zr6Var, int i2) {
        this.a = i2;
        this.b = zr6Var;
        this.c = kr6Var;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        int i2 = this.a;
        kr6 kr6Var = this.c;
        zr6 zr6Var = this.b;
        switch (i2) {
            case 0:
                f68 f68Var = (f68) zr6Var.getValue();
                if (f68Var != null) {
                    ((lr6) kr6Var).a.e(new e68(f68Var));
                    zr6Var.setValue(null);
                }
                break;
            default:
                ot3 ot3Var = (ot3) zr6Var.getValue();
                if (ot3Var != null) {
                    pt3 pt3Var = new pt3(ot3Var);
                    if (kr6Var != null) {
                        ((lr6) kr6Var).a.e(pt3Var);
                    }
                    zr6Var.setValue(null);
                }
                break;
        }
    }
}
