package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ug7 extends yg7 {
    public static final ug7 c = new ug7(1, 0, 2);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        int iD = pc0Var.d(0);
        int iO = on9Var.o();
        int i2 = on9Var.u;
        int iC = on9Var.C(on9Var.p(i2), on9Var.b);
        int iF = on9Var.f(on9Var.p(i2 + 1), on9Var.b);
        for (int iMax = Math.max(iC, iF - iD); iMax < iF; iMax++) {
            Object obj = on9Var.c[on9Var.g(iMax)];
            if (obj instanceof tr8) {
                kfaVar.v(((tr8) obj).a, iO - iMax, -1, -1);
            } else if (obj instanceof to8) {
                ((to8) obj).c();
            }
        }
        iw6.U(iD > 0);
        int i3 = on9Var.u;
        int iC2 = on9Var.C(on9Var.p(i3), on9Var.b);
        int iF2 = on9Var.f(on9Var.p(i3 + 1), on9Var.b) - iD;
        iw6.U(iF2 >= iC2);
        on9Var.A(iF2, iD, i3);
        int i4 = on9Var.f3824i;
        if (i4 >= iC2) {
            on9Var.f3824i = i4 - iD;
        }
    }

    @Override // defpackage.yg7
    public final String b(int i2) {
        return i2 == 0 ? "count" : super.b(i2);
    }
}
