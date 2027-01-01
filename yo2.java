package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yo2 {
    public final List a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;

    public yo2(List list, String str, String str2, boolean z, int i2, int i3) {
        list.getClass();
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo2)) {
            return false;
        }
        yo2 yo2Var = (yo2) obj;
        return Intrinsics.b(this.a, yo2Var.a) && Intrinsics.b(this.b, yo2Var.b) && Intrinsics.b(this.c, yo2Var.c) && this.d == yo2Var.d && this.e == yo2Var.e && this.f == yo2Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Integer.hashCode(this.f) + ij6.d(this.e, qub.a((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageData(firstPageItems=");
        sb.append(this.a);
        sb.append(", firstPageLastBookId=");
        sb.append(this.b);
        sb.append(", firstPageShowSessionId=");
        dv9.y(sb, this.c, ", firstPageHasMoreData=", this.d, ", firstPageResultCount=");
        return js1.h(this.e, this.f, ", gridShelfUiStyle=", ")", sb);
    }
}
