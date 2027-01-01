package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tf8 {
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public tf8(String str, String str2, Long l, String str3, String str4, String str5, String str6) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf8)) {
            return false;
        }
        tf8 tf8Var = (tf8) obj;
        return Intrinsics.b(this.a, tf8Var.a) && Intrinsics.b(this.b, tf8Var.b) && Intrinsics.b(this.c, tf8Var.c) && Intrinsics.b(this.d, tf8Var.d) && Intrinsics.b(this.e, tf8Var.e) && Intrinsics.b(this.f, tf8Var.f) && Intrinsics.b(this.g, tf8Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = y02.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iD + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("RSIMMessage(msgID=", this.a, ", type=", this.b, ", tsMs=");
        sbO.append(this.c);
        sbO.append(", title=");
        sbO.append(this.d);
        sbO.append(", body=");
        dv9.x(sbO, this.e, ", action=", this.f, ", extra=");
        return dv9.l(sbO, this.g, ")");
    }
}
