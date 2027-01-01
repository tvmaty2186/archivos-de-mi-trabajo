package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ys9 {
    public float a;
    public double b;
    public boolean c;

    public final long a(float f, float f2, long j) {
        if (!this.c) {
            if (this.a == Float.MAX_VALUE) {
                j2b.h("Error: Final position of the spring must be set before the animation starts");
                return 0L;
            }
            this.c = true;
        }
        float f3 = f - this.a;
        double d = j / 1000.0d;
        double d2 = this.b;
        double d3 = f3;
        double d4 = (d2 * d3) + ((double) f2);
        double d5 = (d4 * d) + d3;
        double dExp = Math.exp((-d2) * d) * d5;
        double dExp2 = Math.exp((-this.b) * d) * d5;
        double d6 = -this.b;
        return (((long) Float.floatToIntBits((float) ((Math.exp(d6 * d) * d4) + (dExp2 * d6)))) & 4294967295L) | (Float.floatToIntBits((float) (dExp + ((double) this.a))) << 32);
    }
}
