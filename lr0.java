package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lr0 extends ve implements am6 {
    public final kj c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr0(kj kjVar, boolean z, Function1 function1) {
        super(function1);
        kjVar.getClass();
        function1.getClass();
        this.c = kjVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        lr0 lr0Var = obj instanceof lr0 ? (lr0) obj : null;
        return lr0Var != null && Intrinsics.b(this.c, lr0Var.c) && this.d == lr0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.ve
    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxChildData(alignment=");
        sb.append(this.c);
        sb.append(", matchParentSize=");
        return v10.k(sb, this.d, ')');
    }
}
