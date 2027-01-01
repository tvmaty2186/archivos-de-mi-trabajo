package defpackage;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fcb {
    public g90 a;
    public String b;
    public final ArrayList c = new ArrayList();

    public static fcb c(String str) {
        if (str.startsWith("CUSTOM")) {
            ccb ccbVar = new ccb();
            ccbVar.d = new float[1];
            return ccbVar;
        }
        switch (str) {
            case "rotationX":
                return new bcb(3);
            case "rotationY":
                return new bcb(4);
            case "translationX":
                return new bcb(7);
            case "translationY":
                return new bcb(8);
            case "translationZ":
                return new bcb(9);
            case "progress":
                ecb ecbVar = new ecb();
                ecbVar.d = false;
                return ecbVar;
            case "scaleX":
                return new bcb(5);
            case "scaleY":
                return new bcb(6);
            case "waveVariesBy":
                return new bcb(0);
            case "rotation":
                return new bcb(2);
            case "elevation":
                return new bcb(1);
            case "transitionPathRotate":
                return new dcb();
            case "alpha":
                return new bcb(0);
            case "waveOffset":
                return new bcb(0);
            default:
                return null;
        }
    }

    public final float a(float f) {
        g90 g90Var = this.a;
        jx6 jx6Var = (jx6) g90Var.g;
        double[] dArr = (double[]) g90Var.f2840h;
        if (jx6Var != null) {
            jx6Var.s(f, dArr);
        } else {
            dArr[0] = ((float[]) g90Var.e)[0];
            dArr[1] = ((float[]) g90Var.f)[0];
            dArr[2] = ((float[]) g90Var.b)[0];
        }
        double[] dArr2 = (double[]) g90Var.f2840h;
        return (float) ((((i93) g90Var.a).J(f, dArr2[1]) * ((double[]) g90Var.f2840h)[2]) + dArr2[0]);
    }

    public final float b(float f) {
        g90 g90Var = this.a;
        i93 i93Var = (i93) g90Var.a;
        jx6 jx6Var = (jx6) g90Var.g;
        double[] dArr = (double[]) g90Var.f2841i;
        double d = 0.0d;
        if (jx6Var != null) {
            double d2 = f;
            jx6Var.w(d2, dArr);
            ((jx6) g90Var.g).s(d2, (double[]) g90Var.f2840h);
        } else {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d3 = f;
        double dJ = i93Var.J(d3, ((double[]) g90Var.f2840h)[1]);
        double d4 = ((double[]) g90Var.f2840h)[1];
        double d5 = ((double[]) g90Var.f2841i)[1];
        double dI = i93Var.I(d3) + d4;
        if (d3 <= 0.0d) {
            d3 = 1.0E-5d;
        } else if (d3 >= 1.0d) {
            d3 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) i93Var.c, d3);
        if (iBinarySearch <= 0 && iBinarySearch != 0) {
            int i2 = -iBinarySearch;
            int i3 = i2 - 1;
            float[] fArr = (float[]) i93Var.b;
            float f2 = fArr[i3];
            int i4 = i2 - 2;
            float f3 = fArr[i4];
            double[] dArr2 = (double[]) i93Var.c;
            double d6 = dArr2[i3];
            double d7 = dArr2[i4];
            double d8 = ((double) (f2 - f3)) / (d6 - d7);
            d = (((double) f3) - (d8 * d7)) + (d3 * d8);
        }
        double dCos = Math.cos(6.283185307179586d * dI) * (d + d5) * 6.283185307179586d;
        double[] dArr3 = (double[]) g90Var.f2841i;
        return (float) ((dCos * ((double[]) g90Var.f2840h)[2]) + (dJ * dArr3[2]) + dArr3[0]);
    }

    public abstract void d(View view, float f);

    public final void e() {
        int i2;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new se7(21));
        double[] dArr = new double[size];
        int i3 = 0;
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        g90 g90Var = new g90();
        i93 i93Var = new i93(28);
        i93Var.b = new float[0];
        i93Var.c = new double[0];
        g90Var.a = i93Var;
        g90Var.b = new float[size];
        g90Var.c = new double[size];
        g90Var.d = new float[size];
        g90Var.e = new float[size];
        g90Var.f = new float[size];
        float[] fArr = new float[size];
        this.a = g90Var;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        g90 g90Var2 = this.a;
        float[] fArr2 = (float[]) g90Var2.d;
        i93 i93Var2 = (i93) g90Var2.a;
        double[] dArr3 = (double[]) g90Var2.c;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, dArr3.length, 3);
        float[] fArr3 = (float[]) g90Var2.b;
        g90Var2.f2840h = new double[fArr3.length + 2];
        g90Var2.f2841i = new double[fArr3.length + 2];
        if (dArr3[0] > 0.0d) {
            i93Var2.z(0.0d, fArr2[0]);
        }
        int length = dArr3.length - 1;
        if (dArr3[length] < 1.0d) {
            i93Var2.z(1.0d, fArr2[length]);
        }
        for (int i4 = 0; i4 < dArr4.length; i4++) {
            double[] dArr5 = dArr4[i4];
            dArr5[0] = ((float[]) g90Var2.e)[i4];
            dArr5[1] = ((float[]) g90Var2.f)[i4];
            dArr5[2] = fArr3[i4];
            i93Var2.z(dArr3[i4], fArr2[i4]);
        }
        int i5 = 0;
        double d = 0.0d;
        while (true) {
            float[] fArr4 = (float[]) i93Var2.b;
            if (i5 >= fArr4.length) {
                break;
            }
            d += (double) fArr4[i5];
            i5++;
        }
        int i6 = 1;
        double d2 = 0.0d;
        while (true) {
            float[] fArr5 = (float[]) i93Var2.b;
            if (i6 >= fArr5.length) {
                break;
            }
            int i7 = i6 - 1;
            float f = (fArr5[i7] + fArr5[i6]) / 2.0f;
            double[] dArr6 = (double[]) i93Var2.c;
            d2 = ((dArr6[i6] - dArr6[i7]) * ((double) f)) + d2;
            i6++;
            i3 = i3;
        }
        int i8 = i3;
        int i9 = i8;
        while (true) {
            float[] fArr6 = (float[]) i93Var2.b;
            if (i9 >= fArr6.length) {
                break;
            }
            fArr6[i9] = (float) (((double) fArr6[i9]) * (d / d2));
            i9++;
        }
        ((double[]) i93Var2.d)[i8] = 0.0d;
        int i10 = 1;
        while (true) {
            float[] fArr7 = (float[]) i93Var2.b;
            if (i10 >= fArr7.length) {
                break;
            }
            int i11 = i10 - 1;
            float f2 = (fArr7[i11] + fArr7[i10]) / 2.0f;
            double[] dArr7 = (double[]) i93Var2.c;
            double d3 = dArr7[i10] - dArr7[i11];
            double[] dArr8 = (double[]) i93Var2.d;
            dArr8[i10] = (d3 * ((double) f2)) + dArr8[i11];
            i10++;
        }
        if (dArr3.length > 1) {
            i2 = i8;
            g90Var2.g = jx6.m(i2, dArr3, dArr4);
        } else {
            i2 = i8;
            g90Var2.g = null;
        }
        jx6.m(i2, dArr, dArr2);
    }

    public final String toString() {
        String str = this.b;
        new DecimalFormat("##.##");
        Iterator it = this.c.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        return str;
    }
}
