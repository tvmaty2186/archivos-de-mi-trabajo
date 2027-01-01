package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kt8 {
    public final int a;
    public final String b;
    public final boolean c;
    public final List d;
    public final int e;
    public final int f;
    public boolean g;

    public kt8(int i2, String str, boolean z, List list, int i3, int i4) {
        list.getClass();
        this.a = i2;
        this.b = str;
        this.c = z;
        this.d = list;
        this.e = i3;
        this.f = i4;
        this.g = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt8)) {
            return false;
        }
        kt8 kt8Var = (kt8) obj;
        return this.a == kt8Var.a && Intrinsics.b(this.b, kt8Var.b) && this.c == kt8Var.c && Intrinsics.b(this.d, kt8Var.d) && this.e == kt8Var.e && this.f == kt8Var.f && this.g == kt8Var.g;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return Boolean.hashCode(this.g) + ij6.d(this.f, ij6.d(this.e, dv9.a(qub.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d), 31), 31);
    }

    public final String toString() {
        boolean z = this.g;
        StringBuilder sbN = dv9.n(this.a, "ReportImpressionInfo(rank=", ", bookId=", this.b, ", hasTrailer=");
        sbN.append(this.c);
        sbN.append(", tagList=");
        sbN.append(this.d);
        sbN.append(", remindStatus=");
        dv9.r(this.e, this.f, ", couponsStatus=", ", alreadyReport=", sbN);
        return js1.l(sbN, z, ")");
    }
}
