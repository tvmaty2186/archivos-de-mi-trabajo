package defpackage;

import com.th3rdwave.safeareacontext.SafeAreaViewMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p39 {
    public final e53 a;
    public final SafeAreaViewMode b;
    public final o39 c;

    public p39(e53 e53Var, SafeAreaViewMode safeAreaViewMode, o39 o39Var) {
        e53Var.getClass();
        safeAreaViewMode.getClass();
        this.a = e53Var;
        this.b = safeAreaViewMode;
        this.c = o39Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p39)) {
            return false;
        }
        p39 p39Var = (p39) obj;
        return Intrinsics.b(this.a, p39Var.a) && this.b == p39Var.b && this.c.equals(p39Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.a + ", mode=" + this.b + ", edges=" + this.c + ")";
    }
}
