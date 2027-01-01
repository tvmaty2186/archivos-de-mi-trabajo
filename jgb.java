package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jgb {
    public final ds5 a;
    public final Function1 b;

    public jgb(ds5 ds5Var, Function1 function1) {
        ds5Var.getClass();
        this.a = ds5Var;
        this.b = function1;
    }

    public final ds5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgb)) {
            return false;
        }
        jgb jgbVar = (jgb) obj;
        return Intrinsics.b(this.a, jgbVar.a) && this.b.equals(jgbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CountDownObserverWrapper(owner=" + this.a + ", observer=" + this.b + ")";
    }
}
