package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yo3 {
    public final a a;
    public ut1 b = null;

    public yo3(a aVar) {
        this.a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yo3) {
            yo3 yo3Var = (yo3) obj;
            if (this.a == yo3Var.a && Intrinsics.b(this.b, yo3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ut1 ut1Var = this.b;
        return iHashCode + (ut1Var == null ? 0 : ut1Var.hashCode());
    }

    public final String toString() {
        return "Dependency(mutex=" + this.a + ", subscriber=" + this.b + ')';
    }
}
