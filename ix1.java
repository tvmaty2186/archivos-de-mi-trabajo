package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ix1 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;

    public ix1(int i2, String str, String str2, String str3, String str4, String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix1)) {
            return false;
        }
        ix1 ix1Var = (ix1) obj;
        return Intrinsics.b(this.a, ix1Var.a) && Intrinsics.b(this.b, ix1Var.b) && this.c == ix1Var.c && Intrinsics.b(this.d, ix1Var.d) && Intrinsics.b(this.e, ix1Var.e) && Intrinsics.b(this.f, ix1Var.f);
    }

    public final String f() {
        return this.d;
    }

    public final int hashCode() {
        return this.f.hashCode() + y02.d(y02.d(ij6.d(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("CurPlayEpisodeInfo(bookId=", this.a, ", chapterId=", this.b, ", chapterOrderId=");
        y02.p(this.c, ", tBookId=", this.d, ", clipId=", sbO);
        return v10.j(sbO, this.e, ", playTraceId=", this.f, ")");
    }
}
