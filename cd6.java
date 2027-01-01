package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class cd6 {
    public final String a;
    public final long b;
    public final String c;
    public final long d;
    public final double e;

    public /* synthetic */ cd6(int i2, long j, long j2, String str, String str2) {
        this(str, j, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? Long.MAX_VALUE : j2, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd6)) {
            return false;
        }
        cd6 cd6Var = (cd6) obj;
        return Intrinsics.b(this.a, cd6Var.a) && d33.e(this.b, cd6Var.b) && Intrinsics.b(this.c, cd6Var.c) && this.d == cd6Var.d && Double.compare(this.e, cd6Var.e) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        c33 c33Var = d33.b;
        return Double.hashCode(this.e) + y02.c(y02.d(y02.c(iHashCode, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "RemoteMediaFileInfo(url=" + this.a + ", pingTime=" + ((Object) d33.l(this.b)) + ", contentType=" + this.c + ", size=" + this.d + ", score=" + this.e + ')';
    }

    public cd6(String str, long j, String str2, long j2, double d) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = j2;
        this.e = d;
    }
}
