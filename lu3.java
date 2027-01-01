package defpackage;

import androidx.compose.foundation.b;
import androidx.compose.ui.node.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lu3 implements cm6, ie7 {
    public Function1 a;
    public no5 b;

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        Function1 function1;
        fm6Var.getClass();
        Function1 function2 = (Function1) fm6Var.b(b.a);
        if (function2 == null && (function1 = this.a) != null) {
            function1.invoke(null);
        }
        this.a = function2;
    }

    @Override // defpackage.ie7
    public final void x(no5 no5Var) {
        Function1 function1;
        no5Var.getClass();
        this.b = no5Var;
        if (!((f) no5Var).Z()) {
            Function1 function2 = this.a;
            if (function2 != null) {
                function2.invoke(null);
                return;
            }
            return;
        }
        no5 no5Var2 = this.b;
        if (no5Var2 == null || !((f) no5Var2).Z() || (function1 = this.a) == null) {
            return;
        }
        function1.invoke(this.b);
    }
}
