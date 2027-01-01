package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nd8 {
    public final ds5 a;
    public final boolean b;

    public nd8(ds5 ds5Var, boolean z) {
        ds5Var.getClass();
        this.a = ds5Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd8)) {
            return false;
        }
        nd8 nd8Var = (nd8) obj;
        return Intrinsics.b(this.a, nd8Var.a) && this.b == nd8Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PvLifecycleOwner(source=" + this.a + ", isDestroyAutoReset=" + this.b + ")";
    }
}
