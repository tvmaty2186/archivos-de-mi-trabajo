package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class czb {
    public final long a;
    public final boolean b;
    public final String c;

    public czb(long j, String str, boolean z) {
        str.getClass();
        this.a = j;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czb)) {
            return false;
        }
        czb czbVar = (czb) obj;
        return this.a == czbVar.a && this.b == czbVar.b && Intrinsics.b(this.c, czbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + qub.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Anr(time=");
        sb.append(this.a);
        sb.append(", isSigFromMe=");
        sb.append(this.b);
        sb.append(", anrTraceFile=");
        return ij6.i(')', this.c, sb);
    }
}
