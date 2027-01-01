package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cu5 extends oy0 {
    public static final n38 f = new n38(10);
    public static final au5 g = new au5(0);

    public cu5() {
        super(g);
    }

    public static bu5 i(int i2, int i3, int i4) {
        bu5 bu5Var = (bu5) f.e();
        if (bu5Var == null) {
            bu5Var = new bu5();
        }
        bu5Var.a = i2;
        bu5Var.c = i3;
        bu5Var.b = i4;
        return bu5Var;
    }

    @Override // defpackage.oy0
    public final /* bridge */ /* synthetic */ void c(int i2, Object obj, Object obj2) {
        throw null;
    }

    public final synchronized void j(dc7 dc7Var, int i2, bu5 bu5Var) {
        super.c(i2, dc7Var, bu5Var);
        if (bu5Var != null) {
            f.d(bu5Var);
        }
    }
}
