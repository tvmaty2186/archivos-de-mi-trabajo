package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ot5 extends AbstractSequentialList {
    public final /* synthetic */ int a;
    public final /* synthetic */ LinkedListMultimap b;

    public /* synthetic */ ot5(LinkedListMultimap linkedListMultimap, int i2) {
        this.a = i2;
        this.b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        int i3 = this.a;
        LinkedListMultimap linkedListMultimap = this.b;
        switch (i3) {
            case 0:
                return new ut5(linkedListMultimap, i2);
            default:
                ut5 ut5Var = new ut5(linkedListMultimap, i2);
                return new qt5(ut5Var, ut5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i2 = this.a;
        LinkedListMultimap linkedListMultimap = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return linkedListMultimap.size;
    }
}
