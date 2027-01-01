package defpackage;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oeb extends reb {
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SparseArray f3797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SparseArray f3798i;
    public float[] j;
    public float[] k;

    @Override // defpackage.reb
    public final boolean b(float f, long j, m94 m94Var, View view) {
        this.a.t(f, this.j);
        float[] fArr = this.j;
        float f2 = fArr[fArr.length - 2];
        float f3 = fArr[fArr.length - 1];
        long j2 = j - this.e;
        if (Float.isNaN(this.f)) {
            float fA = m94Var.a(view, this.g);
            this.f = fA;
            if (Float.isNaN(fA)) {
                this.f = 0.0f;
            }
        }
        float f4 = (float) ((((j2 * 1.0E-9d) * ((double) f2)) + ((double) this.f)) % 1.0d);
        this.f = f4;
        this.e = j;
        float fSin = (float) Math.sin(f4 * 6.2831855f);
        this.d = false;
        int i2 = 0;
        while (true) {
            float[] fArr2 = this.k;
            if (i2 >= fArr2.length) {
                break;
            }
            boolean z = this.d;
            float f5 = this.j[i2];
            this.d = z | (((double) f5) != 0.0d);
            fArr2[i2] = (f5 * fSin) + f3;
            i2++;
        }
        yk7.c0((vn1) this.f3797h.valueAt(0), view, this.k);
        if (f2 != 0.0f) {
            this.d = true;
        }
        return this.d;
    }

    @Override // defpackage.reb
    public final void c(int i2) {
        SparseArray sparseArray = this.f3797h;
        int size = sparseArray.size();
        int iC = ((vn1) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        int i3 = iC + 2;
        this.j = new float[i3];
        this.k = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i3);
        for (int i4 = 0; i4 < size; i4++) {
            int iKeyAt = sparseArray.keyAt(i4);
            vn1 vn1Var = (vn1) sparseArray.valueAt(i4);
            float[] fArr = (float[]) this.f3798i.valueAt(i4);
            dArr[i4] = ((double) iKeyAt) * 0.01d;
            vn1Var.b(this.j);
            int i5 = 0;
            while (true) {
                float[] fArr2 = this.j;
                if (i5 < fArr2.length) {
                    dArr2[i4][i5] = fArr2[i5];
                    i5++;
                }
            }
            double[] dArr3 = dArr2[i4];
            dArr3[iC] = fArr[0];
            dArr3[iC + 1] = fArr[1];
        }
        this.a = jx6.m(i2, dArr, dArr2);
    }
}
