package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ll3 implements nl3 {
    public final String a;
    public final Throwable b;

    public ll3(String str) {
        this.a = str;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll3)) {
            return false;
        }
        ll3 ll3Var = (ll3) obj;
        return Intrinsics.b(this.a, ll3Var.a) && Intrinsics.b(this.b, ll3Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failure(code=" + this.a + ", cause=" + this.b + ")";
    }

    public ll3(String str, Throwable th) {
        this.a = str;
        this.b = th;
    }
}
