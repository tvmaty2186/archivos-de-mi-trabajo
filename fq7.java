package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fq7 implements cm6 {
    public final Function1 a;

    public fq7(Function1 function1) {
        this.a = function1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fq7) && ((fq7) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        this.a.invoke(fm6Var.b(b.a));
    }
}
