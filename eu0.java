package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eu0 {
    public String a;
    public int b;
    public int c;
    public int d;
    public String e;
    public long f;

    public eu0(int i2, int i3, int i4, long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str2;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu0)) {
            return false;
        }
        eu0 eu0Var = (eu0) obj;
        return Intrinsics.b(this.a, eu0Var.a) && this.b == eu0Var.b && this.c == eu0Var.c && this.d == eu0Var.d && Intrinsics.b(this.e, eu0Var.e) && this.f == eu0Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + y02.d(ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e);
    }

    public final String toString() {
        String str = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        String str2 = this.e;
        long j = this.f;
        StringBuilder sbL = v10.l(i2, "Record(date=", str, ", dayCount=", ", totalCount=");
        dv9.r(i3, i4, ", unpaidPanelCount=", ", unpaidPanelDate=", sbL);
        qub.y(sbL, str2, ", updateTime=", j);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ eu0() {
        this(0, 0, 0, 0L, "", "");
    }
}
