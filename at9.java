package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class at9 implements rw9 {
    public double a;
    public double b;
    public double c;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f293i;

    @Override // defpackage.rw9
    public final float a() {
        return 0.0f;
    }

    @Override // defpackage.rw9
    public final boolean b() {
        double d = ((double) this.e) - this.c;
        double d2 = this.b;
        double d3 = this.f;
        return Math.sqrt((((d2 * d) * d) + ((d3 * d3) * ((double) this.g))) / d2) <= ((double) this.f292h);
    }

    @Override // defpackage.rw9
    public final float getInterpolation(float f) {
        double d = f - this.d;
        double d2 = this.b;
        double d3 = this.a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d2 / ((double) this.g)) * d) * 4.0d)) + 1.0d);
        double d4 = d / ((double) iSqrt);
        int i2 = 0;
        while (i2 < iSqrt) {
            double d5 = this.e;
            double d6 = this.c;
            double d7 = d4;
            double d8 = this.f;
            double d9 = this.g;
            double d10 = ((((((-d2) * (d5 - d6)) - (d3 * d8)) / d9) * d7) / 2.0d) + d8;
            double d11 = ((((-((((d7 * d10) / 2.0d) + d5) - d6)) * d2) - (d10 * d3)) / d9) * d7;
            double d12 = (d11 / 2.0d) + d8;
            float f2 = (float) (d8 + d11);
            this.f = f2;
            float f3 = (float) ((d12 * d7) + d5);
            this.e = f3;
            int i3 = this.f293i;
            if (i3 > 0) {
                if (f3 < 0.0f && (i3 & 1) == 1) {
                    this.e = -f3;
                    this.f = -f2;
                }
                float f4 = this.e;
                if (f4 > 1.0f && (i3 & 2) == 2) {
                    this.e = 2.0f - f4;
                    this.f = -this.f;
                }
            }
            i2++;
            d4 = d7;
        }
        this.d = f;
        return this.e;
    }
}
