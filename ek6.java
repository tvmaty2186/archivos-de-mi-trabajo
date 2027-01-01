package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ek6 {
    public final SparseArray a;
    public bna b;

    public ek6(int i2) {
        this.a = new SparseArray(i2);
    }

    public final void a(bna bnaVar, int i2, int i3) {
        int iA = bnaVar.a(i2);
        SparseArray sparseArray = this.a;
        ek6 ek6Var = sparseArray == null ? null : (ek6) sparseArray.get(iA);
        if (ek6Var == null) {
            ek6Var = new ek6(1);
            sparseArray.put(bnaVar.a(i2), ek6Var);
        }
        if (i3 > i2) {
            ek6Var.a(bnaVar, i2 + 1, i3);
        } else {
            ek6Var.b = bnaVar;
        }
    }
}
