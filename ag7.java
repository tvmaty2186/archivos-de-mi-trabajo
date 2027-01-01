package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ag7 extends yg7 {
    public static final ag7 c = new ag7(0, 2, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        ek ekVar = (ek) pc0Var.e(0);
        Object objE = pc0Var.e(1);
        if (objE instanceof tr8) {
            ((ArrayList) kfaVar.b).add(((tr8) objE).a);
        }
        if (on9Var.n != 0) {
            iw6.o("Can only append a slot if not current inserting");
            throw null;
        }
        int i2 = on9Var.f3824i;
        int i3 = on9Var.j;
        int iC = on9Var.c(ekVar);
        int iF = on9Var.f(on9Var.p(iC + 1), on9Var.b);
        on9Var.f3824i = iF;
        on9Var.j = iF;
        on9Var.s(1, iC);
        if (i2 >= iF) {
            i2++;
            i3++;
        }
        on9Var.c[iF] = objE;
        on9Var.f3824i = i2;
        on9Var.j = i3;
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        if (i2 == 0) {
            return "anchor";
        }
        return i2 == 1 ? "value" : super.c(i2);
    }
}
