package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ty2 {
    public final long a;
    public final File b;

    public ty2(long j, File file) {
        this.a = j;
        this.b = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty2)) {
            return false;
        }
        ty2 ty2Var = (ty2) obj;
        return d33.e(this.a, ty2Var.a) && this.b.equals(ty2Var.b);
    }

    public final int hashCode() {
        c33 c33Var = d33.b;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DownloadData(executionTime=" + ((Object) d33.l(this.a)) + ", output=" + this.b + ')';
    }
}
