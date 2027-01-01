package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rt5 implements Iterator {
    public final HashSet a;
    public tt5 b;
    public tt5 c;
    public int d;
    public final /* synthetic */ LinkedListMultimap e;

    public rt5(LinkedListMultimap linkedListMultimap) {
        this.e = linkedListMultimap;
        this.a = new HashSet(qhc.n(linkedListMultimap.keySet().size()));
        this.b = linkedListMultimap.head;
        this.d = linkedListMultimap.modCount;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e.modCount == this.d) {
            return this.b != null;
        }
        cp.m();
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        tt5 tt5Var;
        if (this.e.modCount != this.d) {
            cp.m();
            return null;
        }
        tt5 tt5Var2 = this.b;
        if (tt5Var2 == null) {
            gha.e();
            return null;
        }
        this.c = tt5Var2;
        Object obj = tt5Var2.a;
        HashSet hashSet = this.a;
        hashSet.add(obj);
        do {
            tt5Var = this.b.c;
            this.b = tt5Var;
            if (tt5Var == null) {
                break;
            }
        } while (!hashSet.add(tt5Var.a));
        return this.c.a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        LinkedListMultimap linkedListMultimap = this.e;
        if (linkedListMultimap.modCount != this.d) {
            cp.m();
            return;
        }
        xz8.s("no calls to next() since the last call to remove()", this.c != null);
        linkedListMultimap.removeAllNodes(this.c.a);
        this.c = null;
        this.d = linkedListMultimap.modCount;
    }
}
