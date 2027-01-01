package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z11 {
    public final int a;
    public final String b;
    public final String c;
    public final b21 d;

    public z11(int i2, String str, String str2, b21 b21Var) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = b21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z11)) {
            return false;
        }
        z11 z11Var = (z11) obj;
        return this.a == z11Var.a && Intrinsics.b(this.b, z11Var.b) && Intrinsics.b(this.c, z11Var.c) && this.d.equals(z11Var.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "ItemData(position=", ", id=", this.b, ", name=");
        sbN.append(this.c);
        sbN.append(", group=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
