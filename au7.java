package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class au7 {
    public static final au7 d = new au7(1.0f, 1.0f);
    public final float a;
    public final float b;
    public final int c;

    static {
        jya.J(0);
        jya.J(1);
    }

    public au7(float f, float f2) {
        bxb.h(f > 0.0f);
        bxb.h(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && au7.class == obj.getClass()) {
            au7 au7Var = (au7) obj;
            if (this.a == au7Var.a && this.b == au7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        int i2 = jya.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
