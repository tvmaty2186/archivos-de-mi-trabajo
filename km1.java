package defpackage;

import com.google.common.collect.ConcurrentHashMultiset;
import com.google.common.primitives.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class km1 extends y1 {
    public final /* synthetic */ ConcurrentHashMultiset e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km1(ConcurrentHashMultiset concurrentHashMultiset) {
        super(concurrentHashMultiset, 0);
        this.e = concurrentHashMultiset;
    }

    @Override // defpackage.y1, defpackage.m76
    public final xq6 c() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        z1 z1Var = (z1) this.d;
        int iDistinctElements = z1Var.distinctElements();
        rv.k(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(a.e(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        te6.L(arrayList, z1Var.entryIterator());
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        z1 z1Var = (z1) this.d;
        int iDistinctElements = z1Var.distinctElements();
        rv.k(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(a.e(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        te6.L(arrayList, z1Var.entryIterator());
        return arrayList.toArray(objArr);
    }
}
