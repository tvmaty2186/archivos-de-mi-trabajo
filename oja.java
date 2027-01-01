package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oja {
    public final yj3 a;
    public final d41 b;

    public oja(yj3 yj3Var, d41 d41Var) {
        this.a = yj3Var;
        this.b = d41Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oja)) {
            return false;
        }
        oja ojaVar = (oja) obj;
        return Intrinsics.b(this.a, ojaVar.a) && Intrinsics.b(this.b, ojaVar.b);
    }

    public final int hashCode() {
        yj3 yj3Var = this.a;
        int iHashCode = (yj3Var == null ? 0 : yj3Var.hashCode()) * 961;
        d41 d41Var = this.b;
        return (iHashCode + (d41Var != null ? d41Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=null, changeSize=" + this.b + ", scale=null)";
    }
}
