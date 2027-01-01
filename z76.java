package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z76 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ z76(int i2, Function1 function1) {
        this.a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Boolean.FALSE);
                break;
            case 1:
                function1.invoke(Boolean.TRUE);
                break;
            default:
                function1.invoke(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
