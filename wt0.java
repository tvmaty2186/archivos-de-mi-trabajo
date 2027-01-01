package defpackage;

import com.newleaf.app.android.victor.cmsrn.bundle.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wt0 {
    public final long a;
    public final vt0 b;
    public final String c;
    public final b d;

    public wt0(long j, vt0 vt0Var, String str, b bVar) {
        this.a = j;
        this.b = vt0Var;
        this.c = str;
        this.d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt0)) {
            return false;
        }
        wt0 wt0Var = (wt0) obj;
        return this.a == wt0Var.a && Intrinsics.b(this.b, wt0Var.b) && Intrinsics.b(this.c, wt0Var.c) && Intrinsics.b(this.d, wt0Var.d);
    }

    public final int hashCode() {
        int iD = y02.d((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
        b bVar = this.d;
        return iD + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        return "ForegroundOperationLease(token=" + this.a + ", identity=" + this.b + ", taskId=" + this.c + ", displacedBackground=" + this.d + ")";
    }
}
