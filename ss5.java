package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ss5 extends jx6 {
    public double[] e;
    public double[][] f;
    public double[] g;

    @Override // defpackage.jx6
    public final double r(double d) {
        double[][] dArr = this.f;
        double[] dArr2 = this.e;
        int length = dArr2.length;
        double d2 = dArr2[0];
        if (d <= d2) {
            return (v(d2) * (d - d2)) + dArr[0][0];
        }
        int i2 = length - 1;
        double d3 = dArr2[i2];
        if (d >= d3) {
            return (v(d3) * (d - d3)) + dArr[i2][0];
        }
        int i3 = 0;
        while (i3 < i2) {
            double d4 = dArr2[i3];
            if (d == d4) {
                return dArr[i3][0];
            }
            int i4 = i3 + 1;
            double d5 = dArr2[i4];
            if (d < d5) {
                double d6 = (d - d4) / (d5 - d4);
                return (dArr[i4][0] * d6) + ((1.0d - d6) * dArr[i3][0]);
            }
            i3 = i4;
        }
        return 0.0d;
    }

    @Override // defpackage.jx6
    public final void s(double d, double[] dArr) {
        double[] dArr2 = this.g;
        double[] dArr3 = this.e;
        int length = dArr3.length;
        double[][] dArr4 = this.f;
        int i2 = 0;
        int length2 = dArr4[0].length;
        double d2 = dArr3[0];
        if (d <= d2) {
            w(d2, dArr2);
            for (int i3 = 0; i3 < length2; i3++) {
                dArr[i3] = ((d - dArr3[0]) * dArr2[i3]) + dArr4[0][i3];
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr3[i4];
        if (d >= d3) {
            w(d3, dArr2);
            while (i2 < length2) {
                dArr[i2] = ((d - dArr3[i4]) * dArr2[i2]) + dArr4[i4][i2];
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < length - 1) {
            if (d == dArr3[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = dArr4[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr3[i7];
            if (d < d4) {
                double d5 = dArr3[i5];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    dArr[i2] = (dArr4[i7][i2] * d6) + ((1.0d - d6) * dArr4[i5][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // defpackage.jx6
    public final void t(double d, float[] fArr) {
        double[] dArr = this.g;
        double[] dArr2 = this.e;
        int length = dArr2.length;
        double[][] dArr3 = this.f;
        int i2 = 0;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            w(d2, dArr);
            for (int i3 = 0; i3 < length2; i3++) {
                fArr[i3] = (float) (((d - dArr2[0]) * dArr[i3]) + dArr3[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr2[i4];
        if (d >= d3) {
            w(d3, dArr);
            while (i2 < length2) {
                fArr[i2] = (float) (((d - dArr2[i4]) * dArr[i2]) + dArr3[i4][i2]);
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < length - 1) {
            if (d == dArr2[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) dArr3[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr2[i7];
            if (d < d4) {
                double d5 = dArr2[i5];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    fArr[i2] = (float) ((dArr3[i7][i2] * d6) + ((1.0d - d6) * dArr3[i5][i2]));
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.jx6
    public final double v(double d) {
        double[] dArr = this.e;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d < d2) {
            d = d2;
        } else {
            d2 = dArr[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr[i3];
            if (d <= d3) {
                double d4 = d3 - dArr[i2];
                double[][] dArr2 = this.f;
                return (dArr2[i3][0] - dArr2[i2][0]) / d4;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v6 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.jx6
    public final void w(double d, double[] dArr) {
        double[] dArr2 = this.e;
        int length = dArr2.length;
        double[][] dArr3 = this.f;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            d = d2;
        } else {
            d2 = dArr2[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d <= d3) {
                double d4 = d3 - dArr2[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = (dArr3[i3][i4] - dArr3[i2][i4]) / d4;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // defpackage.jx6
    public final double[] x() {
        return this.e;
    }
}
