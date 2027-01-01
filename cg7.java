package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cg7 extends yg7 {
    public static final cg7 c = new cg7(0, 2, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        ((Function1) pc0Var.e(0)).invoke((xl1) pc0Var.e(1));
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        if (i2 == 0) {
            return "anchor";
        }
        return i2 == 1 ? "composition" : super.c(i2);
    }
}
