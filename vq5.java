package defpackage;

import com.facebook.react.uimanager.LengthPercentageType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vq5 {
    public final float a;
    public final LengthPercentageType b;

    public vq5(float f, LengthPercentageType lengthPercentageType) {
        lengthPercentageType.getClass();
        this.a = f;
        this.b = lengthPercentageType;
    }

    public final float a(float f) {
        LengthPercentageType lengthPercentageType = LengthPercentageType.PERCENT;
        LengthPercentageType lengthPercentageType2 = this.b;
        float f2 = this.a;
        return lengthPercentageType2 == lengthPercentageType ? (f2 / 100.0f) * f : f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq5)) {
            return false;
        }
        vq5 vq5Var = (vq5) obj;
        return Float.compare(this.a, vq5Var.a) == 0 && this.b == vq5Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LengthPercentage(value=" + this.a + ", type=" + this.b + ")";
    }
}
