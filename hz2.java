package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hz2 implements jz2 {
    public final String a;
    public final Throwable b;
    public final int c;

    public hz2(String str, Throwable th, int i2) {
        str.getClass();
        this.a = str;
        this.b = th;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz2)) {
            return false;
        }
        hz2 hz2Var = (hz2) obj;
        return Intrinsics.b(this.a, hz2Var.a) && Intrinsics.b(this.b, hz2Var.b) && this.c == hz2Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (th == null ? 0 : th.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failure(code=");
        sb.append(this.a);
        sb.append(", cause=");
        sb.append(this.b);
        sb.append(", retry=");
        return js1.k(sb, ")", this.c);
    }
}
