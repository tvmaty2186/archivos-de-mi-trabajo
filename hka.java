package defpackage;

import com.google.common.collect.TreeMultiset;
import com.google.common.collect.r2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hka extends yq6 {
    public final /* synthetic */ r2 a;
    public final /* synthetic */ TreeMultiset b;

    public hka(TreeMultiset treeMultiset, r2 r2Var) {
        this.a = r2Var;
        this.b = treeMultiset;
    }

    @Override // defpackage.wq6
    public final int getCount() {
        r2 r2Var = this.a;
        int i2 = r2Var.b;
        return i2 == 0 ? this.b.count(r2Var.a) : i2;
    }

    @Override // defpackage.wq6
    public final Object getElement() {
        return this.a.a;
    }
}
