package com.google.common.collect;

import defpackage.cp;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class p extends AbstractCollection {
    public final Object a;
    public Collection b;
    public final p c;
    public final Collection d;
    public final /* synthetic */ AbstractMapBasedMultimap e;

    public p(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Collection collection, p pVar) {
        this.e = abstractMapBasedMultimap;
        this.a = obj;
        this.b = collection;
        this.c = pVar;
        this.d = pVar == null ? null : pVar.b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        c();
        boolean zIsEmpty = this.b.isEmpty();
        boolean zAdd = this.b.add(obj);
        if (zAdd) {
            AbstractMapBasedMultimap.access$208(this.e);
            if (zIsEmpty) {
                b();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.b.addAll(collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.e, this.b.size() - size);
            if (size == 0) {
                b();
            }
        }
        return zAddAll;
    }

    public final void b() {
        p pVar = this.c;
        if (pVar != null) {
            pVar.b();
        } else {
            this.e.map.put(this.a, this.b);
        }
    }

    public final void c() {
        Collection collection;
        p pVar = this.c;
        if (pVar != null) {
            pVar.c();
            if (pVar.b == this.d) {
                return;
            }
            cp.m();
            return;
        }
        if (!this.b.isEmpty() || (collection = (Collection) this.e.map.get(this.a)) == null) {
            return;
        }
        this.b = collection;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.b.clear();
        AbstractMapBasedMultimap.access$220(this.e, size);
        e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        c();
        return this.b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        c();
        return this.b.containsAll(collection);
    }

    public final void e() {
        p pVar = this.c;
        if (pVar != null) {
            pVar.e();
        } else if (this.b.isEmpty()) {
            this.e.map.remove(this.a);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        c();
        return this.b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c();
        return new h(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        c();
        boolean zRemove = this.b.remove(obj);
        if (zRemove) {
            AbstractMapBasedMultimap.access$210(this.e);
            e();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.b.removeAll(collection);
        if (zRemoveAll) {
            AbstractMapBasedMultimap.access$212(this.e, this.b.size() - size);
            e();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.b.retainAll(collection);
        if (zRetainAll) {
            AbstractMapBasedMultimap.access$212(this.e, this.b.size() - size);
            e();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        c();
        return this.b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        c();
        return this.b.toString();
    }
}
