package defpackage;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ydb extends beb {
    public SparseArray f;
    public float[] g;

    @Override // defpackage.beb
    public final void b(float f, int i2) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    @Override // defpackage.beb
    public final void c(View view, float f) {
        this.a.t(f, this.g);
        yk7.c0((vn1) this.f.valueAt(0), view, this.g);
    }

    @Override // defpackage.beb
    public final void d(int i2) {
        SparseArray sparseArray = this.f;
        int size = sparseArray.size();
        int iC = ((vn1) sparseArray.valueAt(0)).c();
        double[] dArr = new double[size];
        this.g = new float[iC];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iC);
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            vn1 vn1Var = (vn1) sparseArray.valueAt(i3);
            dArr[i3] = ((double) iKeyAt) * 0.01d;
            vn1Var.b(this.g);
            int i4 = 0;
            while (true) {
                float[] fArr = this.g;
                if (i4 < fArr.length) {
                    dArr2[i3][i4] = fArr[i4];
                    i4++;
                }
            }
        }
        this.a = jx6.m(i2, dArr, dArr2);
    }
}
