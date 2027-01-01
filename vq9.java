package defpackage;

import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vq9 {
    public final MetricAffectingSpan a;
    public final int b;
    public final int c;

    public vq9(MetricAffectingSpan metricAffectingSpan, int i2, int i3) {
        this.a = metricAffectingSpan;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq9)) {
            return false;
        }
        vq9 vq9Var = (vq9) obj;
        return this.a.equals(vq9Var.a) && this.b == vq9Var.b && this.c == vq9Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanRange(span=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        return v10.g(sb, this.c, ')');
    }
}
