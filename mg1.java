package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mg1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rn4 b;

    public /* synthetic */ mg1(rn4 rn4Var, int i2) {
        this.a = i2;
        this.b = rn4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        rn4 rn4Var = this.b;
        switch (i2) {
            case 0:
                rn4Var.onSuccess();
                break;
            default:
                rn4Var.onSuccess();
                break;
        }
        return Unit.a;
    }
}
