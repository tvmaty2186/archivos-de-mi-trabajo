package defpackage;

import coil.size.Precision;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pc2 {
    public final rm9 a;
    public final Scale b;
    public final Precision c;
    public final Boolean d;

    public pc2(rm9 rm9Var, Scale scale, Precision precision, Boolean bool) {
        this.a = rm9Var;
        this.b = scale;
        this.c = precision;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc2)) {
            return false;
        }
        pc2 pc2Var = (pc2) obj;
        return Intrinsics.b(this.a, pc2Var.a) && this.b == pc2Var.b && this.c == pc2Var.c && Intrinsics.b(this.d, pc2Var.d);
    }

    public final int hashCode() {
        rm9 rm9Var = this.a;
        int iHashCode = (rm9Var != null ? rm9Var.hashCode() : 0) * 31;
        Scale scale = this.b;
        int iHashCode2 = (iHashCode + (scale != null ? scale.hashCode() : 0)) * 887503681;
        Precision precision = this.c;
        int iHashCode3 = (iHashCode2 + (precision != null ? precision.hashCode() : 0)) * 961;
        Boolean bool = this.d;
        return (iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 923521;
    }
}
