package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class x76 extends k53 {
    public final float e;

    public x76(float f) {
        super(0);
        this.e = f - 0.001f;
    }

    @Override // defpackage.k53
    public final void l(float f, float f2, float f3, th9 th9Var) {
        double d = this.e;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        th9Var.e(f2 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        th9Var.d(f2, (float) (-((Math.sqrt(2.0d) * d) - d)));
        th9Var.d(f2 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
