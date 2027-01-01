package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uy2 {
    public final String a;
    public final nc2 b;

    public uy2(String str, nc2 nc2Var) {
        str.getClass();
        this.a = str;
        this.b = nc2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy2)) {
            return false;
        }
        uy2 uy2Var = (uy2) obj;
        return Intrinsics.b(this.a, uy2Var.a) && this.b.equals(uy2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DownloadTask(url=" + this.a + ", deferred=" + this.b + ')';
    }
}
