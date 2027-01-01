package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rh1 {
    public boolean a = false;
    public String b = "";
    public String c = "";
    public Integer d = -1;
    public String e = "";
    public String f = "";
    public String g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4050h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4051i = "";
    public String j = "";
    public String k = "";
    public Function1 l = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh1)) {
            return false;
        }
        rh1 rh1Var = (rh1) obj;
        return this.a == rh1Var.a && Intrinsics.b(this.b, rh1Var.b) && Intrinsics.b(this.c, rh1Var.c) && Intrinsics.b(this.d, rh1Var.d) && this.e.equals(rh1Var.e) && this.f.equals(rh1Var.f) && Intrinsics.b(this.g, rh1Var.g) && this.f4050h == rh1Var.f4050h && this.f4051i.equals(rh1Var.f4051i) && this.j.equals(rh1Var.j) && Intrinsics.b(this.k, rh1Var.k) && Intrinsics.b(this.l, rh1Var.l);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iD = y02.d(y02.d((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31, this.e), 31, this.f);
        String str3 = this.g;
        int iD2 = y02.d(y02.d(ij6.d(this.f4050h, (iD + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.f4051i), 31, this.j);
        String str4 = this.k;
        int iHashCode4 = (iD2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Function1 function1 = this.l;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.a;
        String str = this.b;
        String str2 = this.c;
        Integer num = this.d;
        String str3 = this.e;
        String str4 = this.f;
        String str5 = this.g;
        int i2 = this.f4050h;
        String str6 = this.f4051i;
        String str7 = this.j;
        String str8 = this.k;
        Function1 function1 = this.l;
        StringBuilder sb = new StringBuilder("CommonCollectParams(isCollect=");
        sb.append(z);
        sb.append(", bookId=");
        sb.append(str);
        sb.append(", chapterId=");
        sb.append(str2);
        sb.append(", position=");
        sb.append(num);
        sb.append(", scene=");
        dv9.x(sb, str3, ", pageName=", str4, ", tBookId=");
        yz0.l(i2, str5, ", videoType=", ", fromPosition=", sb);
        dv9.x(sb, str6, ", playTraceId=", str7, ", reportInfo=");
        sb.append(str8);
        sb.append(", result=");
        sb.append(function1);
        sb.append(")");
        return sb.toString();
    }
}
