package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nb2 extends kha {
    public final boolean A;
    public final SparseArray B;
    public final SparseBooleanArray C;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public nb2(pb2 pb2Var) {
        b(pb2Var);
        this.u = pb2Var.u;
        this.v = pb2Var.v;
        this.w = pb2Var.w;
        this.x = pb2Var.x;
        this.y = pb2Var.y;
        this.z = pb2Var.z;
        this.A = pb2Var.A;
        SparseArray sparseArray = pb2Var.B;
        SparseArray sparseArray2 = new SparseArray();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            sparseArray2.put(sparseArray.keyAt(i2), new HashMap((Map) sparseArray.valueAt(i2)));
        }
        this.B = sparseArray2;
        this.C = pb2Var.C.clone();
    }

    @Override // defpackage.kha
    public final kha c(String[] strArr) {
        super.c(strArr);
        return this;
    }

    public final void d(int i2) {
        this.t.remove(Integer.valueOf(i2));
    }

    public nb2() {
        this.B = new SparseArray();
        this.C = new SparseBooleanArray();
        this.u = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.A = true;
    }
}
