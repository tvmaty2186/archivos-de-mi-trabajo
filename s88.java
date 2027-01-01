package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s88 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final boolean e;
    public final int f;
    public final Function0 g;

    public s88(String str, String str2, String str3, Integer num, boolean z, int i2, Function0 function0, int i3) {
        str2 = (i3 & 2) != 0 ? null : str2;
        str3 = (i3 & 4) != 0 ? null : str3;
        num = (i3 & 8) != 0 ? null : num;
        z = (i3 & 16) != 0 ? false : z;
        i2 = (i3 & 128) != 0 ? 0 : i2;
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = z;
        this.f = i2;
        this.g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s88)) {
            return false;
        }
        s88 s88Var = (s88) obj;
        return Intrinsics.b(this.a, s88Var.a) && Intrinsics.b(this.b, s88Var.b) && Intrinsics.b(this.c, s88Var.c) && Intrinsics.b(this.d, s88Var.d) && this.e == s88Var.e && this.f == s88Var.f && this.g.equals(s88Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        return this.g.hashCode() + ij6.d(this.f, ij6.d(1, ij6.d(1, qub.a((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31, 31, this.e), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ProfileListItem(title=", this.a, ", subtitle=", this.b, ", value=");
        sbO.append(this.c);
        sbO.append(", iconRes=");
        sbO.append(this.d);
        sbO.append(", showRedPoint=");
        sbO.append(this.e);
        sbO.append(", titleMaxLines=1, subtitleMaxLines=1, badgeCount=");
        sbO.append(this.f);
        sbO.append(", action=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
