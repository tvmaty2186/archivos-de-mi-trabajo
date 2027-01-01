package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qg7 extends yg7 {
    public static final qg7 c = new qg7(0, 1, 1);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        ((ArrayList) kfaVar.d).add((Function0) pc0Var.e(0));
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        return i2 == 0 ? "effect" : super.c(i2);
    }
}
