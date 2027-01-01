package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b35 b;

    public /* synthetic */ u25(b35 b35Var, int i2) {
        this.a = i2;
        this.b = b35Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        b35 b35Var = this.b;
        switch (i2) {
            case 0:
                b35Var.r.invoke("title");
                break;
            case 1:
                b35Var.r.invoke("intro");
                break;
            case 2:
                jv7 jv7Var = b35Var.m;
                if (jv7Var != null) {
                    jv7Var.invoke();
                }
                break;
            case 3:
                jv7 jv7Var2 = b35Var.m;
                if (jv7Var2 != null) {
                    jv7Var2.invoke();
                }
                break;
            default:
                b35Var.o.invoke();
                break;
        }
        return Unit.a;
    }
}
