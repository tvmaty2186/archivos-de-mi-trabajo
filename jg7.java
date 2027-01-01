package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jg7 extends yg7 {
    public static final jg7 c = new jg7(0, 3, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        mn9 mn9Var = (mn9) pc0Var.e(1);
        ek ekVar = (ek) pc0Var.e(0);
        lp3 lp3Var = (lp3) pc0Var.e(2);
        on9 on9VarF = mn9Var.f();
        try {
            if (!lp3Var.j.e0()) {
                iw6.o("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            lp3Var.f3586i.d0(i0Var, on9VarF, kfaVar);
            Unit unit = Unit.a;
            on9VarF.e(true);
            on9Var.d();
            ekVar.getClass();
            on9Var.t(mn9Var, mn9Var.b(ekVar));
            on9Var.j();
        } catch (Throwable th) {
            on9VarF.e(false);
            throw th;
        }
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        if (i2 == 0) {
            return "anchor";
        }
        if (i2 == 1) {
            return "from";
        }
        return i2 == 2 ? "fixups" : super.c(i2);
    }
}
