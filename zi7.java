package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zi7 extends aj7 {
    public final jw5 a;
    public final jw5 b;

    public zi7(jw5 jw5Var, jw5 jw5Var2) {
        this.a = jw5Var;
        this.b = jw5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi7)) {
            return false;
        }
        zi7 zi7Var = (zi7) obj;
        return this.a.equals(zi7Var.a) && Intrinsics.b(this.b, zi7Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jw5 jw5Var = this.b;
        return iHashCode + (jw5Var == null ? 0 : jw5Var.hashCode());
    }

    public final String toString() {
        String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.a + "\n                    ";
        jw5 jw5Var = this.b;
        if (jw5Var != null) {
            str = str + "|   mediatorLoadStates: " + jw5Var + '\n';
        }
        return zy9.d(str.concat("|)"));
    }
}
