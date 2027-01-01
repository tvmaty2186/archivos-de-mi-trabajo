package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zxa {
    public final int a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public zxa(int i2, String str, String str2, List list, List list2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zxa)) {
            return false;
        }
        zxa zxaVar = (zxa) obj;
        return this.a == zxaVar.a && Intrinsics.b(this.b, zxaVar.b) && Intrinsics.b(this.c, zxaVar.c) && Intrinsics.b(this.d, zxaVar.d) && Intrinsics.b(this.e, zxaVar.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.e;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "UserPreferenceUiContent(scene=", ", title=", this.b, ", desc=");
        js1.t(sbN, this.c, ", tasteProfile=", this.d, ", splitGroup=");
        return dv9.m(sbN, this.e, ")");
    }
}
