package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class re {
    public final boolean a;
    public final String b;
    public final String c;
    public final int d;

    public re(boolean z, String str, String str2, int i2) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re)) {
            return false;
        }
        re reVar = (re) obj;
        return this.a == reVar.a && Intrinsics.b(this.b, reVar.b) && this.c.equals(reVar.c) && this.d == reVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + y02.d(y02.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExposureCountContext(isCmsSdk=");
        sb.append(this.a);
        sb.append(", uid=");
        sb.append(this.b);
        sb.append(", bookId=");
        return qub.e(this.d, this.c, ", displayPosition=", ")", sb);
    }
}
