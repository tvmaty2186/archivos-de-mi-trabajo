package defpackage;

import com.google.common.collect.a2;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z1 extends AbstractCollection implements xq6 {
    private transient Set<Object> elementSet;
    private transient Set<wq6> entrySet;

    public int add(Object obj, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return a2.a(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new x1(this);
    }

    public Set<wq6> createEntrySet() {
        return new y1(this, 0);
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public Set<Object> elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.elementSet = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    public Set<wq6> entrySet() {
        Set<wq6> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<wq6> setCreateEntrySet = createEntrySet();
        this.entrySet = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, defpackage.xq6
    public final boolean equals(Object obj) {
        return a2.d(this, obj);
    }

    @Override // java.util.Collection, defpackage.xq6
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof xq6) {
            collection = ((xq6) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof xq6) {
            collection = ((xq6) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public int setCount(Object obj, int i2) {
        rv.k(i2, "count");
        int iCount = count(obj);
        int i3 = i2 - iCount;
        if (i3 > 0) {
            add(obj, i3);
            return iCount;
        }
        if (i3 < 0) {
            remove(obj, -i3);
        }
        return iCount;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    public boolean setCount(Object obj, int i2, int i3) {
        rv.k(i2, "oldCount");
        rv.k(i3, "newCount");
        if (count(obj) != i2) {
            return false;
        }
        setCount(obj, i3);
        return true;
    }
}
