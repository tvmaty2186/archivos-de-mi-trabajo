package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ub3 implements tb3 {
    public final /* synthetic */ wb3 a;

    public ub3(wb3 wb3Var) {
        this.a = wb3Var;
    }

    @Override // defpackage.tb3
    public final boolean a(int i2, String str) {
        str.getClass();
        wb3 wb3Var = this.a;
        return wb3Var.c == i2 && Intrinsics.b(wb3Var.i(), str);
    }
}
