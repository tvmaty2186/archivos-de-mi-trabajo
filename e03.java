package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e03 implements f03 {
    public final nx0 a;
    public final Function1 b;

    public e03(nx0 nx0Var, Function1 function1) {
        nx0Var.getClass();
        function1.getClass();
        this.a = nx0Var;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e03)) {
            return false;
        }
        e03 e03Var = (e03) obj;
        return Intrinsics.b(this.a, e03Var.a) && Intrinsics.b(this.b, e03Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.f03
    public final void q(ep5 ep5Var) {
        g03 g03Var = this.a.b;
        g03Var.getClass();
        g03Var.a.invoke(ep5Var);
    }

    public final String toString() {
        return "DrawContentCacheModifier(cacheDrawScope=" + this.a + ", onBuildDrawCache=" + this.b + ')';
    }
}
