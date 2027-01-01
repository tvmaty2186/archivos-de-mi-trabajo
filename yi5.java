package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yi5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4636i;
    public final int j;

    public yi5(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, long j, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
        this.f4635h = str7;
        this.f4636i = j;
        this.j = i2;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.g);
        sb.append("|");
        sb.append(this.f4635h);
        sb.append("|");
        sb.append(this.a);
        return v10.j(sb, "|", this.b, "|", this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi5)) {
            return false;
        }
        yi5 yi5Var = (yi5) obj;
        return this.a.equals(yi5Var.a) && this.b.equals(yi5Var.b) && this.c.equals(yi5Var.c) && this.d.equals(yi5Var.d) && this.e == yi5Var.e && Intrinsics.b(this.f, yi5Var.f) && Intrinsics.b(this.g, yi5Var.g) && Intrinsics.b(this.f4635h, yi5Var.f4635h) && this.f4636i == yi5Var.f4636i && this.j == yi5Var.j;
    }

    public final int hashCode() {
        int iA = qub.a(y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4635h;
        return Integer.hashCode(this.j) + y02.c((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f4636i);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("JsErrorEvent(name=", this.a, ", message=", this.b, ", stack=");
        dv9.x(sbO, this.c, ", source=", this.d, ", fatal=");
        sbO.append(this.e);
        sbO.append(", bundleVersion=");
        sbO.append(this.f);
        sbO.append(", bundleName=");
        dv9.x(sbO, this.g, ", comp=", this.f4635h, ", timestampMs=");
        yz0.r(sbO, this.f4636i, ", times=", this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
