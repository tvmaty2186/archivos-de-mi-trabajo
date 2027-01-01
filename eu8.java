package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eu8 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2717h;

    public eu8(String str, String str2, String str3, int i2, String str4, String str5, int i3, String str6) {
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = str3;
        this.e = str4;
        this.f = i3;
        this.g = str5;
        this.f2717h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu8)) {
            return false;
        }
        eu8 eu8Var = (eu8) obj;
        return Intrinsics.b(this.a, eu8Var.a) && Intrinsics.b(this.b, eu8Var.b) && this.c == eu8Var.c && Intrinsics.b(this.d, eu8Var.d) && Intrinsics.b(this.e, eu8Var.e) && this.f == eu8Var.f && Intrinsics.b(this.g, eu8Var.g) && Intrinsics.b(this.f2717h, eu8Var.f2717h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iD = ij6.d(this.c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.d;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iD2 = ij6.d(this.f, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.g;
        return this.f2717h.hashCode() + ((iD2 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ReportRequestParam(bookId=", this.a, ", chapterId=", this.b, ", reportId=");
        y02.p(this.c, ", content=", this.d, ", email=", sbO);
        yz0.l(this.f, this.e, ", reportType=", ", playListId=", sbO);
        return v10.j(sbO, this.g, ", reportReason=", this.f2717h, ")");
    }
}
