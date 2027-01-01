package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l21 {
    public final String a;
    public final int b;
    public final List c;

    public l21(String str, int i2, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = i2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l21)) {
            return false;
        }
        l21 l21Var = (l21) obj;
        return Intrinsics.b(this.a, l21Var.a) && this.b == l21Var.b && Intrinsics.b(this.c, l21Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return dv9.m(v10.l(this.b, "FilterRequestParam(conditions=", this.a, ", sortType=", ", reportParams="), this.c, ")");
    }
}
