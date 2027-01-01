package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sj0 implements ij {
    public final float a;

    public sj0(float f) {
        this.a = f;
    }

    public final int a(int i2, LayoutDirection layoutDirection) {
        layoutDirection.getClass();
        float f = i2 / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f2 = this.a;
        if (layoutDirection != layoutDirection2) {
            f2 *= -1.0f;
        }
        return m96.c((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sj0) && Float.valueOf(this.a).equals(Float.valueOf(((sj0) obj).a));
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return ij6.p(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
