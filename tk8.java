package defpackage;

import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tk8 {
    public final Point a;
    public int b;
    public final Point c;
    public boolean d;
    public boolean e;
    public float f;
    public boolean g;

    public tk8(Point point, int i2, Point point2, boolean z, boolean z2, float f, boolean z3) {
        point.getClass();
        point2.getClass();
        this.a = point;
        this.b = i2;
        this.c = point2;
        this.d = z;
        this.e = z2;
        this.f = f;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk8)) {
            return false;
        }
        tk8 tk8Var = (tk8) obj;
        return Intrinsics.b(this.a, tk8Var.a) && this.b == tk8Var.b && Intrinsics.b(this.c, tk8Var.c) && this.d == tk8Var.d && this.e == tk8Var.e && Float.compare(this.f, tk8Var.f) == 0 && this.g == tk8Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + js1.a(this.f, qub.a(qub.a((this.c.hashCode() + ij6.d(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        int i2 = this.b;
        boolean z = this.d;
        boolean z2 = this.e;
        float f = this.f;
        boolean z3 = this.g;
        StringBuilder sb = new StringBuilder("ReactScrollViewScrollState(finalAnimatedPositionScroll=");
        sb.append(this.a);
        sb.append(", scrollAwayPaddingTop=");
        sb.append(i2);
        sb.append(", lastStateUpdateScroll=");
        sb.append(this.c);
        sb.append(", isCanceled=");
        sb.append(z);
        sb.append(", isFinished=");
        sb.append(z2);
        sb.append(", decelerationRate=");
        sb.append(f);
        sb.append(", isUpdatedByScroll=");
        return js1.l(sb, z3, ")");
    }

    public tk8() {
        this(new Point(), 0, new Point(-1, -1), false, true, 0.985f, false);
    }
}
