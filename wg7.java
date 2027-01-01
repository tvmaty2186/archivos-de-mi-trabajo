package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wg7 extends yg7 {
    public static final wg7 c = new wg7(0, 2, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        ((Function2) pc0Var.e(1)).invoke(i0Var.c, pc0Var.e(0));
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        if (i2 == 0) {
            return "value";
        }
        return i2 == 1 ? "block" : super.c(i2);
    }
}
