package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kg8 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public kg8(long j, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kg8)) {
            return false;
        }
        kg8 kg8Var = (kg8) obj;
        return Intrinsics.b(this.a, kg8Var.a) && Intrinsics.b(this.b, kg8Var.b) && this.c == kg8Var.c && Intrinsics.b(this.d, kg8Var.d) && Intrinsics.b(this.e, kg8Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = y02.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c);
        String str3 = this.d;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("RankPageHeadInfo(title=", this.a, ", subtitle=", this.b, ", count_down=");
        qub.w(sbO, this.c, ", rules=", this.d);
        return ij6.q(sbO, ", moduleName=", this.e, ")");
    }
}
