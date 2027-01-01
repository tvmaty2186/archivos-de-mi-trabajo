package defpackage;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x78 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zz0 b;

    public /* synthetic */ x78(zz0 zz0Var, int i2) {
        this.a = i2;
        this.b = zz0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        zz0 zz0Var = this.b;
        switch (i2) {
            case 0:
                px8 px8Var = Result.Companion;
                Unit unit = Unit.a;
                zz0Var.resumeWith(Result.m806constructorimpl(unit));
                return unit;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (zz0Var.t() instanceof g67) {
                    zz0Var.resumeWith(Result.m806constructorimpl(bool));
                }
                return Unit.a;
        }
    }
}
