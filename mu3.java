package defpackage;

import com.newleaf.app.android.victor.util.FoldState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mu3 {
    public final boolean a;
    public final FoldState b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public mu3(boolean z, FoldState foldState, boolean z2, boolean z3, boolean z4) {
        foldState.getClass();
        this.a = z;
        this.b = foldState;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu3)) {
            return false;
        }
        mu3 mu3Var = (mu3) obj;
        return this.a == mu3Var.a && this.b == mu3Var.b && this.c == mu3Var.c && this.d == mu3Var.d && this.e == mu3Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + qub.a(qub.a((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoldableState(isFoldable=");
        sb.append(this.a);
        sb.append(", foldState=");
        sb.append(this.b);
        sb.append(", isFlat=");
        sb.append(this.c);
        sb.append(", isHalfOpened=");
        sb.append(this.d);
        sb.append(", isFolded=");
        return js1.l(sb, this.e, ")");
    }

    public /* synthetic */ mu3() {
        this(false, FoldState.UNKNOWN, false, false, false);
    }
}
