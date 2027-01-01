package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qb2 extends mha {
    public static final /* synthetic */ int P = 0;
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final SparseArray N;
    public final SparseBooleanArray O;

    static {
        new qb2(new ob2());
    }

    public qb2(ob2 ob2Var) {
        super(ob2Var);
        this.A = ob2Var.A;
        this.B = ob2Var.B;
        this.C = ob2Var.C;
        this.D = ob2Var.D;
        this.E = ob2Var.E;
        this.F = ob2Var.F;
        this.G = ob2Var.G;
        this.H = ob2Var.H;
        this.I = ob2Var.I;
        this.J = ob2Var.J;
        this.K = ob2Var.K;
        this.L = ob2Var.L;
        this.M = ob2Var.M;
        this.N = ob2Var.N;
        this.O = ob2Var.O;
    }

    @Override // defpackage.mha
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qb2.class == obj.getClass()) {
            qb2 qb2Var = (qb2) obj;
            if (super.equals(qb2Var) && this.A == qb2Var.A && this.B == qb2Var.B && this.C == qb2Var.C && this.D == qb2Var.D && this.E == qb2Var.E && this.F == qb2Var.F && this.G == qb2Var.G && this.H == qb2Var.H && this.I == qb2Var.I && this.J == qb2Var.J && this.K == qb2Var.K && this.L == qb2Var.L && this.M == qb2Var.M) {
                SparseBooleanArray sparseBooleanArray = qb2Var.O;
                SparseBooleanArray sparseBooleanArray2 = this.O;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            SparseArray sparseArray = qb2Var.N;
                            SparseArray sparseArray2 = this.N;
                            int size2 = sparseArray2.size();
                            if (sparseArray.size() != size2) {
                                break;
                            }
                            for (int i3 = 0; i3 < size2; i3++) {
                                int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i3));
                                if (iIndexOfKey < 0) {
                                    break;
                                }
                                Map map = (Map) sparseArray2.valueAt(i3);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() != map.size()) {
                                    break;
                                }
                                for (Map.Entry entry : map.entrySet()) {
                                    xga xgaVar = (xga) entry.getKey();
                                    if (!map2.containsKey(xgaVar) || !iya.a(entry.getValue(), map2.get(xgaVar))) {
                                        break;
                                    }
                                }
                            }
                            return true;
                        }
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i2)) < 0) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.mha
    public final int hashCode() {
        return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + (this.J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0)) * 31) + (this.M ? 1 : 0);
    }
}
