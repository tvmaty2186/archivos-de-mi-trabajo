package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kt1 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public kt1(String str, String str2, int i2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt1)) {
            return false;
        }
        kt1 kt1Var = (kt1) obj;
        return Intrinsics.b(this.a, kt1Var.a) && Intrinsics.b(this.b, kt1Var.b) && this.c == kt1Var.c && this.d == kt1Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ij6.d(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("CountryRegion(countryName=", this.a, ", countryCode=", this.b, ", phoneLength=");
        sbO.append(this.c);
        sbO.append(", isSelected=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
