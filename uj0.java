package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uj0 implements kj {
    public final float a;
    public final float b;

    public uj0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final long a(long j, long j2, LayoutDirection layoutDirection) {
        layoutDirection.getClass();
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f3 = this.a;
        if (layoutDirection != layoutDirection2) {
            f3 *= -1.0f;
        }
        return r34.d(m96.c((f3 + 1.0f) * f), m96.c((1.0f + this.b) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj0)) {
            return false;
        }
        uj0 uj0Var = (uj0) obj;
        return Float.valueOf(this.a).equals(Float.valueOf(uj0Var.a)) && Float.valueOf(this.b).equals(Float.valueOf(uj0Var.b));
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.a);
        sb.append(", verticalBias=");
        return ij6.p(sb, this.b, ')');
    }
}
