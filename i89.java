package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i89 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final List e;

    public i89(int i2, String str, String str2, int i3, List list) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = i3;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i89)) {
            return false;
        }
        i89 i89Var = (i89) obj;
        return this.a == i89Var.a && Intrinsics.b(this.b, i89Var.b) && Intrinsics.b(this.c, i89Var.c) && this.d == i89Var.d && Intrinsics.b(this.e, i89Var.e);
    }

    public final int hashCode() {
        int iD = ij6.d(12004, Integer.hashCode(this.a) * 31, 31);
        String str = this.b;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iD2 = ij6.d(this.d, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        List list = this.e;
        return iD2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "SearchSeriesItem(position=", ", shelfId=12004, seriesId=", this.b, ", title=");
        yz0.l(this.d, this.c, ", seriesCount=", ", list=", sbN);
        return dv9.m(sbN, this.e, ")");
    }
}
