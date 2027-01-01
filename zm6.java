package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zm6 extends jx6 {
    public final double[] e;
    public final double[][] f;
    public final double[][] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double[] f4747h;

    public zm6(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f4747h = new double[length2];
        int i2 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i2, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i3 = 0; i3 < length2; i3++) {
            int i4 = 0;
            while (i4 < i2) {
                int i5 = i4 + 1;
                double d = dArr[i5] - dArr[i4];
                double[] dArr5 = dArr3[i4];
                double d2 = (dArr2[i5][i3] - dArr2[i4][i3]) / d;
                dArr5[i3] = d2;
                if (i4 == 0) {
                    dArr4[i4][i3] = d2;
                } else {
                    dArr4[i4][i3] = (dArr3[i4 - 1][i3] + d2) * 0.5d;
                }
                i4 = i5;
            }
            dArr4[i2][i3] = dArr3[length - 2][i3];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < length2; i7++) {
                double d3 = dArr3[i6][i7];
                if (d3 == 0.0d) {
                    dArr4[i6][i7] = 0.0d;
                    dArr4[i6 + 1][i7] = 0.0d;
                } else {
                    double d4 = dArr4[i6][i7] / d3;
                    int i8 = i6 + 1;
                    double d5 = dArr4[i8][i7] / d3;
                    double dHypot = Math.hypot(d4, d5);
                    if (dHypot > 9.0d) {
                        double d6 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i6];
                        double[] dArr7 = dArr3[i6];
                        dArr6[i7] = d4 * d6 * dArr7[i7];
                        dArr4[i8][i7] = d6 * d5 * dArr7[i7];
                    }
                }
            }
        }
        this.e = dArr;
        this.f = dArr2;
        this.g = dArr4;
    }

    public static double N(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d2 * 6.0d;
        double d9 = d * 3.0d;
        return (d * d5) + ((ij6.a(d9, d5, d7, ij6.a(d9, d6, d7, ij6.a(d7, 6.0d, d3, (d8 * d4) + (((-6.0d) * d7) * d4)) - (d8 * d3))) - (((2.0d * d) * d6) * d2)) - (((4.0d * d) * d5) * d2));
    }

    public static double O(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d7 * d2;
        double d9 = d7 * 3.0d;
        double dA = (ij6.a(d8, 2.0d, d3, (d9 * d4) + (((-2.0d) * d8) * d4)) - (d9 * d3)) + d3;
        double d10 = d * d6;
        double d11 = (d10 * d8) + dA;
        double d12 = d * d5;
        return (d12 * d2) + ((((d8 * d12) + d11) - (d10 * d7)) - (((d * 2.0d) * d5) * d7));
    }

    @Override // defpackage.jx6
    public final double r(double d) {
        double[] dArr = this.e;
        int length = dArr.length;
        double d2 = dArr[0];
        double[][] dArr2 = this.f;
        if (d <= d2) {
            return (v(d2) * (d - d2)) + dArr2[0][0];
        }
        int i2 = length - 1;
        double d3 = dArr[i2];
        if (d >= d3) {
            return (v(d3) * (d - d3)) + dArr2[i2][0];
        }
        int i3 = 0;
        while (i3 < i2) {
            double d4 = dArr[i3];
            if (d == d4) {
                return dArr2[i3][0];
            }
            int i4 = i3 + 1;
            double d5 = dArr[i4];
            if (d < d5) {
                double d6 = d5 - d4;
                double d7 = (d - d4) / d6;
                double d8 = dArr2[i3][0];
                double d9 = dArr2[i4][0];
                double[][] dArr3 = this.g;
                return O(d6, d7, d8, d9, dArr3[i3][0], dArr3[i4][0]);
            }
            i3 = i4;
        }
        return 0.0d;
    }

    @Override // defpackage.jx6
    public final void s(double d, double[] dArr) {
        double[] dArr2 = this.e;
        int length = dArr2.length;
        double[][] dArr3 = this.f;
        int i2 = 0;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        double[] dArr4 = this.f4747h;
        if (d <= d2) {
            w(d2, dArr4);
            for (int i3 = 0; i3 < length2; i3++) {
                dArr[i3] = ((d - dArr2[0]) * dArr4[i3]) + dArr3[0][i3];
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr2[i4];
        if (d >= d3) {
            w(d3, dArr4);
            while (i2 < length2) {
                dArr[i2] = ((d - dArr2[i4]) * dArr4[i2]) + dArr3[i4][i2];
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d == dArr2[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = dArr3[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr2[i7];
            if (d < d4) {
                double d5 = dArr2[i5];
                double d6 = d4 - d5;
                double d7 = (d - d5) / d6;
                while (i2 < length2) {
                    double d8 = dArr3[i5][i2];
                    double d9 = dArr3[i7][i2];
                    double[][] dArr5 = this.g;
                    dArr[i2] = O(d6, d7, d8, d9, dArr5[i5][i2], dArr5[i7][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // defpackage.jx6
    public final void t(double d, float[] fArr) {
        double[] dArr = this.e;
        int length = dArr.length;
        double[][] dArr2 = this.f;
        int i2 = 0;
        int length2 = dArr2[0].length;
        double d2 = dArr[0];
        double[] dArr3 = this.f4747h;
        if (d <= d2) {
            w(d2, dArr3);
            for (int i3 = 0; i3 < length2; i3++) {
                fArr[i3] = (float) (((d - dArr[0]) * dArr3[i3]) + dArr2[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        double d3 = dArr[i4];
        if (d >= d3) {
            w(d3, dArr3);
            while (i2 < length2) {
                fArr[i2] = (float) (((d - dArr[i4]) * dArr3[i2]) + dArr2[i4][i2]);
                i2++;
            }
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            if (d == dArr[i5]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) dArr2[i5][i6];
                }
            }
            int i7 = i5 + 1;
            double d4 = dArr[i7];
            if (d < d4) {
                double d5 = dArr[i5];
                double d6 = d4 - d5;
                double d7 = (d - d5) / d6;
                while (i2 < length2) {
                    double d8 = dArr2[i5][i2];
                    double d9 = dArr2[i7][i2];
                    double[][] dArr4 = this.g;
                    fArr[i2] = (float) O(d6, d7, d8, d9, dArr4[i5][i2], dArr4[i7][i2]);
                    i2++;
                }
                return;
            }
            i5 = i7;
        }
    }

    @Override // defpackage.jx6
    public final double v(double d) {
        double[] dArr = this.e;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d >= d2) {
            d2 = dArr[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr[i3];
            if (d2 <= d3) {
                double d4 = dArr[i2];
                double d5 = d3 - d4;
                double[][] dArr2 = this.f;
                double d6 = dArr2[i2][0];
                double d7 = dArr2[i3][0];
                double[][] dArr3 = this.g;
                return N(d5, (d2 - d4) / d5, d6, d7, dArr3[i2][0], dArr3[i3][0]) / d5;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    @Override // defpackage.jx6
    public final void w(double d, double[] dArr) {
        double[] dArr2 = this.e;
        int length = dArr2.length;
        double[][] dArr3 = this.f;
        int length2 = dArr3[0].length;
        double d2 = dArr2[0];
        if (d > d2) {
            d2 = dArr2[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d2 <= d3) {
                double d4 = dArr2[i2];
                double d5 = d3 - d4;
                double d6 = (d2 - d4) / d5;
                for (int i4 = 0; i4 < length2; i4++) {
                    double d7 = dArr3[i2][i4];
                    double d8 = dArr3[i3][i4];
                    double[][] dArr4 = this.g;
                    dArr[i4] = N(d5, d6, d7, d8, dArr4[i2][i4], dArr4[i3][i4]) / d5;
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
