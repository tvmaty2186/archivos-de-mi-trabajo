package defpackage;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lg7 extends yg7 {
    public static final lg7 c = new lg7(3, 0, 2);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        i0Var.f(pc0Var.d(0), pc0Var.d(1), pc0Var.d(2));
    }

    @Override // defpackage.yg7
    public final String b(int i2) {
        if (i2 == 0) {
            return "from";
        }
        if (i2 == 1) {
            return TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO;
        }
        return i2 == 2 ? "count" : super.b(i2);
    }
}
