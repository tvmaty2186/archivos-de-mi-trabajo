package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nt5 extends AbstractSequentialList {
    public final /* synthetic */ Object a;
    public final /* synthetic */ LinkedListMultimap b;

    public nt5(LinkedListMultimap linkedListMultimap, Object obj) {
        this.a = obj;
        this.b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new vt5(this.b, this.a, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        st5 st5Var = (st5) this.b.keyToKeyList.get(this.a);
        if (st5Var == null) {
            return 0;
        }
        return st5Var.c;
    }
}
