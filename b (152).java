package androidx.constraintlayout.core.widgets.analyzer;

import defpackage.bf2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class b extends a {
    public int m;

    public b(h hVar) {
        super(hVar);
        if (hVar instanceof e) {
            this.e = DependencyNode$Type.HORIZONTAL_DIMENSION;
        } else {
            this.e = DependencyNode$Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.a
    public final void d(int i2) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i2;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            bf2 bf2Var = (bf2) obj;
            bf2Var.a(bf2Var);
        }
    }
}
