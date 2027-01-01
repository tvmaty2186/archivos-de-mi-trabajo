package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dq5 {
    public volatile Object a;
    public final Object b;
    public final Object c;

    public dq5() {
        this.b = new Object();
        this.c = sz1.class.getName();
    }

    public hv5 a(pz2 pz2Var) {
        hv5 hv5Var;
        int i2 = pz2Var.b;
        synchronized (this) {
            try {
                hv5Var = (((hv5) this.a) == null || ((hv5) this.a).a != i2) ? null : (hv5) this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hv5Var == null ? (hv5) ((SparseArray) this.b).get(i2) : hv5Var;
    }

    public dq5(j72 j72Var) {
        this.b = new SparseArray();
        this.c = j72Var;
    }
}
