package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ww1 implements b53 {
    public final float a;

    public ww1(float f) {
        this.a = f;
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f3;
        return (f3 * f3 * f3) + (3.0f * f2 * f4 * f3 * f3) + (f * 3.0f * f4 * f4 * f3);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ww1) && this.a == ((ww1) obj).a;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + js1.a(this.a, js1.a(0.0f, Float.hashCode(0.4f) * 31, 31), 31);
    }

    @Override // defpackage.b53
    public final float i(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        while (true) {
            float f4 = (f2 + f3) / 2.0f;
            float fA = a(0.4f, this.a, f4);
            if (Math.abs(f - fA) < 0.001f) {
                return a(0.0f, 1.0f, f4);
            }
            if (fA < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
    }
}
