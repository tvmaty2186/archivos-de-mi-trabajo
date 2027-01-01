package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rq6 extends z1 {
    public final w1 a;

    public rq6(w1 w1Var) {
        this.a = w1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // defpackage.xq6
    public final int count(Object obj) {
        Collection collection = (Collection) qhc.Q(obj, this.a.asMap());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // defpackage.z1
    public final int distinctElements() {
        return this.a.asMap().size();
    }

    @Override // defpackage.z1
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.z1, defpackage.xq6
    public final Set elementSet() {
        return this.a.keySet();
    }

    @Override // defpackage.z1
    public final Iterator entryIterator() {
        return new d3(this.a.asMap().entrySet().iterator(), 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new j76(this.a.entries().iterator());
    }

    @Override // defpackage.xq6
    public final int remove(Object obj, int i2) {
        rv.k(i2, "occurrences");
        if (i2 == 0) {
            return count(obj);
        }
        Collection collection = (Collection) qhc.Q(obj, this.a.asMap());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i2 >= size) {
            collection.clear();
            return size;
        }
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            it.next();
            it.remove();
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.size();
    }
}
