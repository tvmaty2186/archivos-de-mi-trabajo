package defpackage;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y81 {
    public static final PointF d = new PointF(0.5f, 0.5f);
    public static final PointF e = new PointF(0.1f, 0.1f);
    public final PointF a;
    public final PointF b;
    public final Long c;

    public y81(PointF pointF, PointF pointF2, Long l) {
        pointF.getClass();
        pointF2.getClass();
        this.a = pointF;
        this.b = pointF2;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y81)) {
            return false;
        }
        y81 y81Var = (y81) obj;
        return Intrinsics.b(this.a, y81Var.a) && Intrinsics.b(this.b, y81Var.b) && Intrinsics.b(this.c, y81Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "ClickArea(center=" + this.a + ", spread=" + this.b + ", seed=" + this.c + ')';
    }

    public /* synthetic */ y81() {
        this(d, e, null);
    }
}
