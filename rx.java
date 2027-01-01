package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rx extends jx6 {
    public final double[] e;
    public final qx[] f;

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, rx] */
    public rx(int[] iArr, double[] dArr, double[][] dArr2) {
        int i2;
        double[] dArr3;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.e = dArr4;
        int i3 = 1;
        obj.f = new qx[dArr4.length - 1];
        boolean z = false;
        int i4 = 0;
        int i5 = 1;
        int i6 = 1;
        rx rxVar = obj;
        while (true) {
            qx[] qxVarArr = rxVar.f;
            if (i4 >= qxVarArr.length) {
                return;
            }
            int i7 = iArr[i4];
            if (i7 == 0) {
                i6 = 3;
            } else if (i7 == i3) {
                i5 = i3;
                i6 = i5;
            } else {
                if (i7 != 2) {
                    if (i7 == 3) {
                        if (i5 != i3) {
                            i5 = i3;
                        }
                        i6 = i5;
                    }
                }
                i5 = 2;
                i6 = i5;
            }
            double d = dArr4[i4];
            int i8 = i4 + 1;
            double d2 = dArr4[i8];
            double[] dArr5 = dArr2[i4];
            double d3 = dArr5[z ? 1 : 0];
            boolean z2 = i3;
            int i9 = i4;
            double d4 = dArr5[z2 ? 1 : 0];
            double[] dArr6 = dArr2[i8];
            double d5 = dArr6[z ? 1 : 0];
            double d6 = dArr6[z2 ? 1 : 0];
            qx qxVar = new qx();
            qxVar.r = z;
            z = i6 == z2 ? z2 ? 1 : 0 : z;
            qxVar.q = z;
            qxVar.c = d;
            qxVar.d = d2;
            double d7 = d2 - d;
            double d8 = 1.0d / d7;
            qxVar.f3994i = d8;
            if (3 == i6) {
                qxVar.r = z2;
            }
            double d9 = d5 - d3;
            int i10 = i5;
            int i11 = i6;
            double d10 = d6 - d4;
            if (qxVar.r || Math.abs(d9) < 0.001d || Math.abs(d10) < 0.001d) {
                i2 = 1;
                qxVar.r = true;
                qxVar.e = d3;
                qxVar.f = d5;
                qxVar.g = d4;
                qxVar.f3993h = d6;
                double dHypot = Math.hypot(d10, d9);
                qxVar.b = dHypot;
                qxVar.n = dHypot * d8;
                qxVar.l = d9 / d7;
                qxVar.m = d10 / d7;
            } else {
                double[] dArr7 = new double[101];
                qxVar.a = dArr7;
                qxVar.j = ((double) (z ? -1 : 1)) * d9;
                qxVar.k = d10 * ((double) (z ? 1 : -1));
                qxVar.l = z ? d5 : d3;
                qxVar.m = z ? d4 : d6;
                double d11 = d4 - d6;
                int i12 = 0;
                double dHypot2 = 0.0d;
                double d12 = 0.0d;
                double d13 = 0.0d;
                while (true) {
                    dArr3 = qx.s;
                    if (i12 >= 91) {
                        break;
                    }
                    double d14 = d11;
                    double radians = Math.toRadians((((double) i12) * 90.0d) / 90.0d);
                    double dSin = Math.sin(radians) * d9;
                    double dCos = Math.cos(radians) * d14;
                    if (i12 > 0) {
                        dHypot2 += Math.hypot(dSin - d12, dCos - d13);
                        dArr3[i12] = dHypot2;
                    }
                    i12++;
                    d13 = dCos;
                    d12 = dSin;
                    d11 = d14;
                }
                qxVar.b = dHypot2;
                for (int i13 = 0; i13 < 91; i13++) {
                    dArr3[i13] = dArr3[i13] / dHypot2;
                }
                for (int i14 = 0; i14 < 101; i14++) {
                    double d15 = ((double) i14) / 100.0d;
                    int iBinarySearch = Arrays.binarySearch(dArr3, d15);
                    if (iBinarySearch >= 0) {
                        dArr7[i14] = ((double) iBinarySearch) / 90.0d;
                    } else if (iBinarySearch == -1) {
                        dArr7[i14] = 0.0d;
                    } else {
                        int i15 = -iBinarySearch;
                        int i16 = i15 - 2;
                        double d16 = dArr3[i16];
                        dArr7[i14] = (((d15 - d16) / (dArr3[i15 - 1] - d16)) + ((double) i16)) / 90.0d;
                    }
                }
                qxVar.n = qxVar.b * qxVar.f3994i;
                i2 = 1;
            }
            qxVarArr[i9] = qxVar;
            rxVar = this;
            dArr4 = dArr;
            i3 = i2;
            i5 = i10;
            i4 = i8;
            i6 = i11;
            z = false;
        }
    }

    @Override // defpackage.jx6
    public final double r(double d) {
        qx[] qxVarArr = this.f;
        qx qxVar = qxVarArr[0];
        double d2 = qxVar.c;
        if (d < d2) {
            double d3 = d - d2;
            if (qxVar.r) {
                return (d3 * qxVarArr[0].l) + qxVar.c(d2);
            }
            qxVar.g(d2);
            return (qxVarArr[0].a() * d3) + qxVarArr[0].e();
        }
        if (d > qxVarArr[qxVarArr.length - 1].d) {
            double d4 = qxVarArr[qxVarArr.length - 1].d;
            double d5 = d - d4;
            int length = qxVarArr.length - 1;
            return (d5 * qxVarArr[length].l) + qxVarArr[length].c(d4);
        }
        for (int i2 = 0; i2 < qxVarArr.length; i2++) {
            qx qxVar2 = qxVarArr[i2];
            if (d <= qxVar2.d) {
                if (qxVar2.r) {
                    return qxVar2.c(d);
                }
                qxVar2.g(d);
                return qxVarArr[i2].e();
            }
        }
        return Double.NaN;
    }

    @Override // defpackage.jx6
    public final void s(double d, double[] dArr) {
        qx[] qxVarArr = this.f;
        qx qxVar = qxVarArr[0];
        double d2 = qxVar.c;
        if (d < d2) {
            double d3 = d - d2;
            if (qxVar.r) {
                double dC = qxVar.c(d2);
                qx qxVar2 = qxVarArr[0];
                dArr[0] = (qxVar2.l * d3) + dC;
                dArr[1] = (d3 * qxVarArr[0].m) + qxVar2.d(d2);
                return;
            }
            qxVar.g(d2);
            dArr[0] = (qxVarArr[0].a() * d3) + qxVarArr[0].e();
            dArr[1] = (qxVarArr[0].b() * d3) + qxVarArr[0].f();
            return;
        }
        if (d <= qxVarArr[qxVarArr.length - 1].d) {
            for (int i2 = 0; i2 < qxVarArr.length; i2++) {
                qx qxVar3 = qxVarArr[i2];
                if (d <= qxVar3.d) {
                    if (qxVar3.r) {
                        dArr[0] = qxVar3.c(d);
                        dArr[1] = qxVarArr[i2].d(d);
                        return;
                    } else {
                        qxVar3.g(d);
                        dArr[0] = qxVarArr[i2].e();
                        dArr[1] = qxVarArr[i2].f();
                        return;
                    }
                }
            }
            return;
        }
        double d4 = qxVarArr[qxVarArr.length - 1].d;
        double d5 = d - d4;
        int length = qxVarArr.length - 1;
        qx qxVar4 = qxVarArr[length];
        if (qxVar4.r) {
            double dC2 = qxVar4.c(d4);
            qx qxVar5 = qxVarArr[length];
            dArr[0] = (qxVar5.l * d5) + dC2;
            dArr[1] = (d5 * qxVarArr[length].m) + qxVar5.d(d4);
            return;
        }
        qxVar4.g(d);
        dArr[0] = (qxVarArr[length].a() * d5) + qxVarArr[length].e();
        dArr[1] = (qxVarArr[length].b() * d5) + qxVarArr[length].f();
    }

    @Override // defpackage.jx6
    public final void t(double d, float[] fArr) {
        qx[] qxVarArr = this.f;
        qx qxVar = qxVarArr[0];
        double d2 = qxVar.c;
        if (d < d2) {
            double d3 = d - d2;
            if (qxVar.r) {
                double dC = qxVar.c(d2);
                qx qxVar2 = qxVarArr[0];
                fArr[0] = (float) ((qxVar2.l * d3) + dC);
                fArr[1] = (float) ((d3 * qxVarArr[0].m) + qxVar2.d(d2));
                return;
            }
            qxVar.g(d2);
            fArr[0] = (float) ((qxVarArr[0].a() * d3) + qxVarArr[0].e());
            fArr[1] = (float) ((qxVarArr[0].b() * d3) + qxVarArr[0].f());
            return;
        }
        if (d <= qxVarArr[qxVarArr.length - 1].d) {
            for (int i2 = 0; i2 < qxVarArr.length; i2++) {
                qx qxVar3 = qxVarArr[i2];
                if (d <= qxVar3.d) {
                    if (qxVar3.r) {
                        fArr[0] = (float) qxVar3.c(d);
                        fArr[1] = (float) qxVarArr[i2].d(d);
                        return;
                    } else {
                        qxVar3.g(d);
                        fArr[0] = (float) qxVarArr[i2].e();
                        fArr[1] = (float) qxVarArr[i2].f();
                        return;
                    }
                }
            }
            return;
        }
        double d4 = qxVarArr[qxVarArr.length - 1].d;
        double d5 = d - d4;
        int length = qxVarArr.length - 1;
        qx qxVar4 = qxVarArr[length];
        if (!qxVar4.r) {
            qxVar4.g(d);
            fArr[0] = (float) qxVarArr[length].e();
            fArr[1] = (float) qxVarArr[length].f();
        } else {
            double dC2 = qxVar4.c(d4);
            qx qxVar5 = qxVarArr[length];
            fArr[0] = (float) ((qxVar5.l * d5) + dC2);
            fArr[1] = (float) ((d5 * qxVarArr[length].m) + qxVar5.d(d4));
        }
    }

    @Override // defpackage.jx6
    public final double v(double d) {
        qx[] qxVarArr = this.f;
        double d2 = qxVarArr[0].c;
        if (d < d2) {
            d = d2;
        }
        if (d > qxVarArr[qxVarArr.length - 1].d) {
            d = qxVarArr[qxVarArr.length - 1].d;
        }
        for (int i2 = 0; i2 < qxVarArr.length; i2++) {
            qx qxVar = qxVarArr[i2];
            if (d <= qxVar.d) {
                if (qxVar.r) {
                    return qxVar.l;
                }
                qxVar.g(d);
                return qxVarArr[i2].a();
            }
        }
        return Double.NaN;
    }

    @Override // defpackage.jx6
    public final void w(double d, double[] dArr) {
        qx[] qxVarArr = this.f;
        double d2 = qxVarArr[0].c;
        if (d < d2) {
            d = d2;
        } else if (d > qxVarArr[qxVarArr.length - 1].d) {
            d = qxVarArr[qxVarArr.length - 1].d;
        }
        for (int i2 = 0; i2 < qxVarArr.length; i2++) {
            qx qxVar = qxVarArr[i2];
            if (d <= qxVar.d) {
                if (qxVar.r) {
                    dArr[0] = qxVar.l;
                    dArr[1] = qxVar.m;
                    return;
                } else {
                    qxVar.g(d);
                    dArr[0] = qxVarArr[i2].a();
                    dArr[1] = qxVarArr[i2].b();
                    return;
                }
            }
        }
    }

    @Override // defpackage.jx6
    public final double[] x() {
        return this.e;
    }
}
