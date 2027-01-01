package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pb2 extends nha {
    public static final pb2 D = new pb2(new nb2());
    public final boolean A;
    public final SparseArray B;
    public final SparseBooleanArray C;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    static {
        js1.p(1000, 1001, 1002, 1003, 1004);
        js1.p(1005, 1006, 1007, 1008, 1009);
        js1.p(TTAdConstant.IMAGE_MODE_1010, TTAdConstant.IMAGE_MODE_1011, TTAdConstant.IMAGE_MODE_1012, 1013, 1014);
        jya.J(1015);
        jya.J(1016);
        jya.J(1017);
        jya.J(1018);
    }

    public pb2(nb2 nb2Var) {
        super(nb2Var);
        this.u = nb2Var.u;
        this.v = nb2Var.v;
        this.w = nb2Var.w;
        this.x = nb2Var.x;
        this.y = nb2Var.y;
        this.z = nb2Var.z;
        this.A = nb2Var.A;
        this.B = nb2Var.B;
        this.C = nb2Var.C;
    }

    @Override // defpackage.nha
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pb2.class == obj.getClass()) {
            pb2 pb2Var = (pb2) obj;
            if (super.equals(pb2Var) && this.u == pb2Var.u && this.v == pb2Var.v && this.w == pb2Var.w && this.x == pb2Var.x && this.y == pb2Var.y && this.z == pb2Var.z && this.A == pb2Var.A) {
                SparseBooleanArray sparseBooleanArray = pb2Var.C;
                SparseBooleanArray sparseBooleanArray2 = this.C;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            SparseArray sparseArray = pb2Var.B;
                            SparseArray sparseArray2 = this.B;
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
                                    wga wgaVar = (wga) entry.getKey();
                                    if (!map2.containsKey(wgaVar) || !Objects.equals(entry.getValue(), map2.get(wgaVar))) {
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

    @Override // defpackage.nha
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.u ? 1 : 0)) * 961) + (this.v ? 1 : 0)) * 961) + (this.w ? 1 : 0)) * 28629151) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0)) * 31) + (this.z ? 1 : 0)) * 961) + (this.A ? 1 : 0)) * 31;
    }
}
