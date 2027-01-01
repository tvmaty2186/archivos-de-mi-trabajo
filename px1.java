package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class px1 extends jx6 {
    public double e;
    public double[] f;

    @Override // defpackage.jx6
    public final double r(double d) {
        return this.f[0];
    }

    @Override // defpackage.jx6
    public final void s(double d, double[] dArr) {
        double[] dArr2 = this.f;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // defpackage.jx6
    public final void t(double d, float[] fArr) {
        int i2 = 0;
        while (true) {
            double[] dArr = this.f;
            if (i2 >= dArr.length) {
                return;
            }
            fArr[i2] = (float) dArr[i2];
            i2++;
        }
    }

    @Override // defpackage.jx6
    public final double v(double d) {
        return 0.0d;
    }

    @Override // defpackage.jx6
    public final void w(double d, double[] dArr) {
        for (int i2 = 0; i2 < this.f.length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    @Override // defpackage.jx6
    public final double[] x() {
        return new double[]{this.e};
    }
}
