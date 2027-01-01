package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mn7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kg5 b;

    public /* synthetic */ mn7(kg5 kg5Var, int i2) {
        this.a = i2;
        this.b = kg5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        kg5 kg5Var = this.b;
        int iIntValue = ((Integer) obj).intValue();
        switch (i2) {
            case 0:
                kg5Var.v.setText(mq5.f(iIntValue));
                break;
            default:
                kg5Var.v.setText(mq5.f(iIntValue));
                break;
        }
        return Unit.a;
    }
}
