package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j16 {
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public j16(int i2, long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j16)) {
            return false;
        }
        j16 j16Var = (j16) obj;
        return Intrinsics.b(this.a, j16Var.a) && Intrinsics.b(this.b, j16Var.b) && this.c == j16Var.c && this.d == j16Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ij6.d(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("FrequencyRecord(configId=", this.a, ", date=", this.b, ", count=");
        sbO.append(this.c);
        sbO.append(", lastShowTime=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
