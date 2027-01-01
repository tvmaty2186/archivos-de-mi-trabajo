package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zq0 extends k53 implements Cloneable {
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4757i;
    public float j;

    @Override // defpackage.k53
    public final void l(float f, float f2, float f3, th9 th9Var) {
        float f4;
        float f5;
        float f6 = this.g;
        if (f6 == 0.0f) {
            th9Var.d(f, 0.0f);
            return;
        }
        float f7 = ((this.f * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.e;
        float f9 = f2 + this.f4757i;
        float fA = y02.a(1.0f, f3, f7, this.f4756h * f3);
        if (fA / f7 >= 1.0f) {
            th9Var.d(f, 0.0f);
            return;
        }
        float f10 = this.j;
        float f11 = f10 * f3;
        boolean z = f10 == -1.0f || Math.abs((f10 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = fA;
            f5 = 0.0f;
        } else {
            f5 = 1.75f;
            f4 = 0.0f;
        }
        float f12 = f7 + f8;
        float f13 = f4 + f8;
        float fSqrt = (float) Math.sqrt((f12 * f12) - (f13 * f13));
        float f14 = f9 - fSqrt;
        float f15 = f9 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f13));
        float f16 = (90.0f - degrees) + f5;
        th9Var.d(f14, 0.0f);
        float f17 = f14 - f8;
        float f18 = f14 + f8;
        float f19 = f8 * 2.0f;
        th9Var.a(f17, 0.0f, f18, f19, 270.0f, degrees);
        if (z) {
            th9Var.a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f16, (f16 * 2.0f) - 180.0f);
        } else {
            float f20 = this.f;
            float f21 = f11 * 2.0f;
            float f22 = f20 + f21;
            float f23 = f9 - f7;
            th9Var.a(f23, -(f11 + f20), f22 + f23, f20 + f11, 180.0f - f16, ((f16 * 2.0f) - 180.0f) / 2.0f);
            float f24 = f9 + f7;
            float f25 = this.f;
            th9Var.d(f24 - ((f25 / 2.0f) + f11), f25 + f11);
            float f26 = this.f;
            th9Var.a(f24 - (f21 + f26), -(f11 + f26), f24, f26 + f11, 90.0f, f16 - 90.0f);
        }
        th9Var.a(f15 - f8, 0.0f, f15 + f8, f19, 270.0f - degrees, degrees);
        th9Var.d(f, 0.0f);
    }

    public final void w(float f) {
        if (f >= 0.0f) {
            this.f4756h = f;
        } else {
            zg0.p("cradleVerticalOffset must be positive.");
        }
    }
}
