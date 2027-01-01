package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ye4 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;

    public ye4(String str, int i2, String str2, String str3) {
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye4)) {
            return false;
        }
        ye4 ye4Var = (ye4) obj;
        return Intrinsics.b(this.a, ye4Var.a) && this.b == ye4Var.b && this.c.equals(ye4Var.c) && Intrinsics.b(this.d, ye4Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = y02.d(ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
        String str2 = this.d;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return v10.j(v10.l(this.b, "HallBookClickInfo(bookId=", this.a, ", shelfId=", ", playTraceId="), this.c, ", reportInfo=", this.d, ")");
    }
}
