package defpackage;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vtb {
    public final kr0 a;
    public final ktb b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vtb(Rect rect, ktb ktbVar) {
        this(new kr0(rect), ktbVar);
        rect.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!vtb.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        vtb vtbVar = (vtb) obj;
        return Intrinsics.b(this.a, vtbVar.a) && Intrinsics.b(this.b, vtbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.a + ", windowInsetsCompat=" + this.b + ')';
    }

    public vtb(kr0 kr0Var, ktb ktbVar) {
        ktbVar.getClass();
        this.a = kr0Var;
        this.b = ktbVar;
    }
}
