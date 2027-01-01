package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p07 {
    public final n07 a;
    public final Exception b;

    public p07(n07 n07Var, Exception exc) {
        this.a = n07Var;
        this.b = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p07)) {
            return false;
        }
        p07 p07Var = (p07) obj;
        return Intrinsics.b(this.a, p07Var.a) && Intrinsics.b(this.b, p07Var.b);
    }

    public final int hashCode() {
        n07 n07Var = this.a;
        int iHashCode = (n07Var == null ? 0 : n07Var.hashCode()) * 31;
        Exception exc = this.b;
        return iHashCode + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        return "Result(state=" + this.a + ", failure=" + this.b + ")";
    }
}
